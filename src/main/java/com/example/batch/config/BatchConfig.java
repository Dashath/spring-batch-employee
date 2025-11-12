package com.example.batch.config;

import com.example.batch.model.EmployeeCsv;
import com.example.batch.entity.ProcessedEmployee;
import com.example.batch.processor.EmployeeProcessor;
import com.example.batch.listener.JobCompletionNotificationListener;
import com.example.batch.repository.ProcessedEmployeeRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Value("${batch.input.file}")
    private String inputFile;

    @Bean
    public FlatFileItemReader<EmployeeCsv> reader() {
        return new FlatFileItemReaderBuilder<EmployeeCsv>()
                .name("employeeItemReader")
                .resource(new ClassPathResource(inputFile))
                .delimited()
                .names("id", "firstName", "lastName", "email", "salary")
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                    setTargetType(EmployeeCsv.class);
                }})
                .build();
    }

    @Bean
    public EmployeeProcessor processor() {
        return new EmployeeProcessor();
    }

    @Bean
    public RepositoryItemWriter<ProcessedEmployee> writer(ProcessedEmployeeRepository repository) {
        RepositoryItemWriter<ProcessedEmployee> writer = new RepositoryItemWriter<>();
        writer.setRepository(repository);
        writer.setMethodName("save");
        return writer;
    }

    @Bean
    public Step importEmployeeStep(JobRepository jobRepository,
                                   PlatformTransactionManager transactionManager,
                                   FlatFileItemReader<EmployeeCsv> reader,
                                   EmployeeProcessor processor,
                                   RepositoryItemWriter<ProcessedEmployee> writer) {
        return new StepBuilder("importEmployeeStep", jobRepository)
                .<EmployeeCsv, ProcessedEmployee>chunk(10, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job importEmployeeJob(JobRepository jobRepository,
                                 JobCompletionNotificationListener listener,
                                 Step importEmployeeStep) {
        return new JobBuilder("importEmployeeJob", jobRepository)
                .listener(listener)
                .start(importEmployeeStep)
                .build();
    }
}
