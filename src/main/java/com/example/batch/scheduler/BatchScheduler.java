package com.example.batch.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class BatchScheduler {

    private static final Logger log = LoggerFactory.getLogger(BatchScheduler.class);

    private final JobLauncher jobLauncher;
    private final Job job;

    public BatchScheduler(JobLauncher jobLauncher, Job job) {
        this.jobLauncher = jobLauncher;
        this.job = job;
    }

    @Scheduled(cron = "0 0/1 * * * ?") // every minute
    public void runJob() {
        try {
            log.info("Scheduled job triggered at {}", Instant.now());
            jobLauncher.run(job, new JobParametersBuilder()
                    .addLong("timestamp", Instant.now().toEpochMilli())
                    .toJobParameters());
        } catch (Exception e) {
            log.error("Failed to run job", e);
        }
    }
}
