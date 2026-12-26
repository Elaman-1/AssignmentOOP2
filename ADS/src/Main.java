import java.util.ArrayList;
import java.util.Collections;
public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Employee e1 = new Employee("John", "Lennon", "Developer", 27045.78);
        Employee e2 = new Employee("Ali", "Nurman", "Manager", 434535.00);
        Employee e3 = new Employee("Bahti", "Yar", "Tester", 777777.77);
        Student s1 = new Student("Ehrezhan", "Lee",  3.9);
        Student s2 = new Student("Itachi", "Uchiha",  2.67);
        Student s3 = new Student("Naruto", "Usumaki",  3.8);
        people.add(e1);
        people.add(e2);
        people.add(e3);
        people.add(s1);
        people.add(s2);
        people.add(s3);
        Collections.sort(people);
        printData(people);
    }
    public static void printData(Iterable<Person> people){
        for(Person person : people){
            System.out.println(            person.toString() +
                    " earns " +
                    String.format("%.2f", person.getPaymentAmount()) +
                    " tenge");

        }
    }


}