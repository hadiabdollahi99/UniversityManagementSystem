package model;

import jakarta.persistence.Entity;

@Entity
public class Student extends People {
    private String major;

    public Student(){

    }

    public Student(String name, String email, String major) {
        super(name, email);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return "Student{" +
                super.toString().replace("People{", "") +
                "major='" + major + '\'' +
                '}';
    }
}


