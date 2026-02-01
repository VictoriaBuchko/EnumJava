package person;

import java.time.LocalDate;

public class MainPerson {
    public static void main(String[] args) {

        Person person = new Person("Бучко Вікторія Ігорівна",
                LocalDate.of(2005, 5, 10),
                "+38012345655",
                "Одеса",
                "Україна",
                "вул. Садова 20");

        System.out.println(person.toString());

        System.out.println("\nВсього створено об'єктів: " + Person.getPersonCount());

        person.setPhoneNumber("+380999999999");
        person.setCity("Київ");

        System.out.println(person.toString());
        System.out.println("\nВсього створено об'єктів: " + Person.getPersonCount());

    }
}