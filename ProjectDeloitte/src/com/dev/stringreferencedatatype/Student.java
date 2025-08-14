package com.dev.stringreferencedatatype;

public class Student {
    private int studentId;
    private String name;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId + " Name: " + name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return this.studentId == other.studentId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(studentId);
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Roshini");
        Student s2 = new Student(101, "reddy");
        Student s3 = new Student(101, "Roshini");

        System.out.println(s1);
        System.out.println(s2);

        System.out.println(s1.equals(s3));

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
    }
}



