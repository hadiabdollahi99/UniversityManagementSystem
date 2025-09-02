package model;

import jakarta.persistence.Entity;

@Entity
public class Professor extends People{
    private Double salary;

    public Professor() {}

    public Professor(String name, String email, Double salary) {
        super(name, email);
        this.salary = salary;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Professor{" +
                super.toString().replace("People{", "") +
                "salary=" + salary +
                '}';
    }
}
