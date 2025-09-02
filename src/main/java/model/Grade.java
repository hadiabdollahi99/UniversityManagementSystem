package model;


import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

@Entity
public class Grade extends BaseEntity<Long> {
    private String semester;
    private Integer value;

    @Transient
    private boolean isPassing;

    public Grade() {

    }

    public Grade(String semester, Integer value) {
        this.semester = semester;
        this.value = value;
        if (value >= 10){
            this.isPassing = true;
        }
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public boolean isPassing() {
        return isPassing;
    }

    public void setPassing(boolean passing) {
        isPassing = passing;
    }

    @Override
    public String toString() {
        return "Grade{" +
                "semester='" + semester + '\'' +
                ", value=" + value +
                ", isPassing=" + isPassing +
                '}';
    }
}
