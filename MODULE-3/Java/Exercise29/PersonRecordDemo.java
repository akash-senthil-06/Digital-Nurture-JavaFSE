package Exercise29;

public class PersonRecordDemo {

    public static void main(String[] args) {
        // create Person records
        Person personA = new Person("Ravi Sharma", 28, "ravi@example.com");
        Person personB = Person.of("Priya Patel", 32, "priya@example.com");
        Person personC = new Person("Ananya Singh", 25, "ananya@example.com");

        // automatically generated accessor methods
        System.out.println("=== Person Records ===");
        System.out.println("Name: " + personA.fullName());
        System.out.println("Age: " + personA.age());
        System.out.println("Email: " + personA.email());

        // toString is auto-generated
        System.out.println("\nRecord toString: " + personB);

        // using our custom method
        System.out.println("\n" + personC.greeting());

        // equals and hashCode are auto-generated
        Person samePerson = new Person("Ravi Sharma", 28, "ravi@example.com");
        System.out.println("\npersonA equals samePerson? " + personA.equals(samePerson));
        System.out.println("personA hashCode: " + personA.hashCode());
        System.out.println("samePerson hashCode: " + samePerson.hashCode());

        // demonstrating immutability
        // personA.age = 30; // compile error - fields are final

        // try invalid age
        try {
            Person bad = new Person("Test", -5, "test@test.com");
        } catch (IllegalArgumentException ex) {
            System.out.println("\nValidation works: " + ex.getMessage());
        }
    }
}
