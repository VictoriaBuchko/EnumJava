package person;

import java.time.LocalDate;
import java.util.Objects;

public class Person {
    private String fullName;
    private LocalDate birthDate;
    private String phoneNumber;
    private String city;
    private String country;
    private String homeAddress;
    private static int personCount = 0;

    public Person() {
        this.fullName = "Невідомо";
        this.birthDate = LocalDate.now();
        this.phoneNumber = "Не вказано";
        this.city = "Не вказано";
        this.country = "Не вказано";
        this.homeAddress = "Не вказано";
        personCount++;
    }


    public Person(String fullName, LocalDate birthDate, String phoneNumber, String city, String country, String homeAddress) {
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
        this.city = city;
        this.country = country;
        this.homeAddress = homeAddress;
        personCount++;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public static int getPersonCount() {
        return personCount;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Person person)) return false;
        return Objects.equals(fullName, person.fullName) && Objects.equals(birthDate, person.birthDate) && Objects.equals(phoneNumber, person.phoneNumber) && Objects.equals(city, person.city) && Objects.equals(country, person.country) && Objects.equals(homeAddress, person.homeAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, birthDate, phoneNumber, city, country, homeAddress);
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", birthDate=" + birthDate +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", homeAddress='" + homeAddress + '\'' +
                '}';
    }
}