package com.student.model;

public class Student {
    private String rollNo;
    private String name;
    private String gender;
    private String course;
    private int semester;
    private String email;
    private String city;

    public Student(String rollNo, String name, String gender, String course, int semester, String email, String city) {
        this.rollNo = rollNo;
        this.name = name;
        this.gender = gender;
        this.course = course;
        this.semester = semester;
        this.email = email;
        this.city = city;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getCourse() { return course; }
    public int getSemester() { return semester; }
    public String getEmail() { return email; }
    public String getCity() { return city; }
}
