package com.example.demo;

public class Student {

    private int id;
    private String name;

    public Student() {
        System.out.println("Student object created");
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + "]";
    }
}

class College {

    private int c_id;
    private String c_name;
    private Student s1;

    
    public College(){
        System.out.println("College object created");
    }
    

    public College(int c_id, String c_name, Student s1) {
        this.c_id = c_id;
        this.c_name = c_name;
        this.s1 = s1;
    }


    public void setCid(int c_id) {
        this.c_id = c_id;
    }

    public void setCname(String c_name) {
        this.c_name = c_name;
    }

    public void setS1(Student s1) {
        this.s1 = s1;
    }
    

    @Override
    public String toString() {
        return "College [c_id=" + c_id +
               ", c_name=" + c_name +
               ", student=" + s1 + "]";
    }


    public int getC_id() {
        return c_id;
    }


    public String getC_name() {
        return c_name;
    }


    public Student getS1() {
        return s1;
    }
}

