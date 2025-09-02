package model;

import jakarta.persistence.Entity;

@Entity
public class Course extends BaseEntity<Long> {
    private String name;
    private Double credits;

    public Course() {

    }

    public Course(String name, Double credits) {
        this.name = name;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getCredits() {
        return credits;
    }

    public void setCredits(Double credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course{" +
                "name='" + name + '\'' +
                ", credits=" + credits +
                '}';
    }
}
