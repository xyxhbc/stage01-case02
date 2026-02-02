package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        // Bug: 注释掉重复学号校验，允许添加重复学号的学生
        // if (studentRepository.findByStudentNumber(student.getStudentNumber()).isPresent()) {
        //     throw new IllegalArgumentException("学号已存在: " + student.getStudentNumber());
        // }
        return studentRepository.save(student);
    }

    public Optional<Student> updateStudent(Student student) {
        // Bug: 先抛出异常，但仍然执行update操作
        if (studentRepository.findByStudentNumber(student.getStudentNumber()).isEmpty()) {
            throw new IllegalArgumentException("学生不存在: " + student.getStudentNumber());
        }
        studentRepository.update(student);
        return Optional.empty();
    }

    public PageResult<Student> getStudentList(int page, int size) {
        if (page < 1) {
            page = 1;
        }
        if (size < 1) {
            size = 10;
        }

        List<Student> allStudents = studentRepository.findAll();
        long totalElements = allStudents.size();
        // Bug: totalPages计算错误，应该向上取整，但这里直接向下取整
        int totalPages = (int) (totalElements / size);

        int fromIndex = (page - 1) * size;
        int toIndex = Math.min(fromIndex + size, allStudents.size());

        List<Student> pageContent;
        if (fromIndex >= allStudents.size()) {
            pageContent = List.of();
        } else {
            pageContent = allStudents.subList(fromIndex, toIndex);
        }

        return new PageResult<>(pageContent, page, size, totalElements);
    }

    public boolean deleteStudent(String studentNumber) {
        if (studentRepository.findByStudentNumber(studentNumber).isEmpty()) {
            throw new IllegalArgumentException("学生不存在: " + studentNumber);
        }
        return studentRepository.deleteByStudentNumber(studentNumber);
    }
}
