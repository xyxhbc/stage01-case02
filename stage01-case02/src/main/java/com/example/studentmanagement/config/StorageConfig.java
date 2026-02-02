package com.example.studentmanagement.config;

import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfig {

    @Value("${student.storage-file:students.json}")
    private String storageFilePath;

    @Bean
    public StudentRepository studentRepository() {
        return new StudentRepository(storageFilePath);
    }
}
