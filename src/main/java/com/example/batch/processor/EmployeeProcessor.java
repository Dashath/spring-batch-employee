package com.example.batch.processor;

import com.example.batch.entity.ProcessedEmployee;
import com.example.batch.model.EmployeeCsv;
import org.springframework.batch.item.ItemProcessor;

public class EmployeeProcessor implements ItemProcessor<EmployeeCsv, ProcessedEmployee> {
    @Override
    public ProcessedEmployee process(EmployeeCsv item) throws Exception {
        ProcessedEmployee pe = new ProcessedEmployee();
        pe.setEmployeeId(item.getId());
        pe.setFullName(item.getFirstName() + " " + item.getLastName());
        pe.setEmail(item.getEmail());
        pe.setSalary(item.getSalary());
        return pe;
    }
}
