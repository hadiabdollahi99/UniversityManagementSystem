package model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class AdministrativeStaff extends People{
    @Enumerated(EnumType.STRING)
    private PositionStatus position;

    public AdministrativeStaff(){

    }

    public AdministrativeStaff(String name, String email, PositionStatus position) {
        super(name, email);
        this.position = position;
    }

    public PositionStatus getPosition() {
        return position;
    }

    public void setPosition(PositionStatus position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "AdministrativeStaff{" +
                super.toString().replace("People{", "") +
                "position=" + position +
                '}';
    }
}
