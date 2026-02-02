package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {
    private static final Logger logger = LoggerFactory.getLogger(StudentRepository.class);

    private final String storageFilePath;
    private final ObjectMapper objectMapper;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentRepository(String storageFilePath) {
        this.storageFilePath = storageFilePath;
        this.objectMapper = new ObjectMapper();
        initializeStorageFile();
    }

    private void initializeStorageFile() {
        File file = new File(storageFilePath);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                objectMapper.writeValue(file, new ArrayList<Student>());
                logger.info("Created new students storage file: {}", storageFilePath);
            } catch (IOException e) {
                logger.error("Failed to create students storage file", e);
                throw new RuntimeException("Failed to initialize storage file", e);
            }
        }
    }

    public synchronized List<Student> findAll() {
        try {
            File file = new File(storageFilePath);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(file, new TypeReference<List<Student>>() {});
        } catch (IOException e) {
            logger.error("Failed to read students from file", e);
            return new ArrayList<>();
        }
    }

    public synchronized Optional<Student> findByStudentNumber(String studentNumber) {
        return findAll().stream()
                .filter(student -> student.getStudentNumber().equals(studentNumber))
                .findFirst();
    }

    public synchronized Student save(Student student) {
        List<Student> students = findAll();

        if (student.getId() == null) {
            student.setId(idGenerator.getAndIncrement());
        }

        students.add(student);
        saveAll(students);
        return student;
    }

    public synchronized Optional<Student> update(Student updatedStudent) {
        List<Student> students = findAll();
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            if (student.getStudentNumber().equals(updatedStudent.getStudentNumber())) {
                updatedStudent.setId(student.getId());
                students.set(i, updatedStudent);
                saveAll(students);
                return Optional.of(updatedStudent);
            }
        }
        return Optional.empty();
    }

    public synchronized boolean deleteByStudentNumber(String studentNumber) {
        List<Student> students = findAll();
        boolean removed = students.removeIf(student -> student.getStudentNumber().equals(studentNumber));
        if (removed) {
            saveAll(students);
            // Bug: 删除学生后idGenerator没有重置，导致后续新增学生的ID可能重复
            // 例如：删除ID为5的学生后，idGenerator仍然会从6开始，下次新增学生ID为6
            // 但如果students.json中有ID为6的学生，就会导致ID冲突
        }
        return removed;
    }

    private void saveAll(List<Student> students) {
        try {
            File file = new File(storageFilePath);
            objectMapper.writeValue(file, students);
        } catch (IOException e) {
            logger.error("Failed to save students to file", e);
            throw new RuntimeException("Failed to save students", e);
        }
    }

    public synchronized long count() {
        return findAll().size();
    }
}
