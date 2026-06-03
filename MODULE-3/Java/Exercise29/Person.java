package Exercise29;

// Java record - automatically generates constructor, getters, equals, hashCode, toString
// Records are immutable data carriers introduced in Java 14 (preview) / Java 16 (stable)
public record Person(String fullName, int age, String email) {

    // compact constructor for validation
    public Person {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150, got: " + age);
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        // normalize name
        fullName = fullName.trim();
    }

    // additional instance method
    public String greeting() {
        return "Hi, I'm " + fullName + " and I'm " + age + " years old.";
    }

    // static factory method
    public static Person of(String name, int age, String email) {
        return new Person(name, age, email);
    }
}
