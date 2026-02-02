package com.example.studentmanagement.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Student {
    private Long id;
    @JsonProperty("student_number")
    private String studentNumber;
    @JsonProperty("student_name")
    private String studentName;
    @JsonProperty("student_class")
    private String studentClass;
    private String birthdate;

    public Student() {
    }

    public Student(Long id, String studentNumber, String studentName, String studentClass, String birthdate) {
        this.id = id;
        this.studentNumber = studentNumber;
        this.studentName = studentName;
        this.studentClass = studentClass;
        this.birthdate = birthdate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }
}
