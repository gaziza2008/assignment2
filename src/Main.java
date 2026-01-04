import java.util.*;

public class Main {

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.println(
                    p.toString() + "earns" +
                    String.format("%.2f", p.getPaymentAmount()) +
                    "tenge"
            );
        }
    }

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("Dias", "Tengebay", "Manager", 27045.78));
        people.add(new Employee("Gaziza", "Seksenbay", "Developer", 50000));
        people.add(new Student("Bertan", "Maidabekuly", 2.5));
        people.add(new Student("Talshyn", "Otegen", 3.2));

        Collections.sort(people);
        printData(people);
    }

}
