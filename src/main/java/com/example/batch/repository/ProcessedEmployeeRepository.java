package com.example.batch.repository;

import com.example.batch.entity.ProcessedEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEmployeeRepository extends JpaRepository<ProcessedEmployee, Long> {
}
