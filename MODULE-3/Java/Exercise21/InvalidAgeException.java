package Exercise21;

// custom exception for invalid age scenarios
public class InvalidAgeException extends Exception {

    // stores the invalid age value for reference
    private int offendingAge;

    // constructor with just a message
    public InvalidAgeException(String message) {
        super(message);
    }

    // constructor with message and the bad age value
    public InvalidAgeException(String message, int ageValue) {
        super(message);
        this.offendingAge = ageValue;
    }

    // retrieve the age that caused this exception
    public int getOffendingAge() {
        return offendingAge;
    }

    // override toString to show meaningful info
    @Override
    public String toString() {
        return "InvalidAgeException: " + getMessage() + " [Age: " + offendingAge + "]";
    }
}
