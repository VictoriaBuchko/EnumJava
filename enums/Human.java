package enums;

import java.time.LocalDate;

public class Human {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;

    public Human() {
        this.firstName = "";
        this.lastName = "";
        this.birthDate = null;
    }

    public Human(String firstName, String lastName, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    public String name() {
        return firstName + " " + lastName;
    }
}