public class TypeCastingExample {
    public static void main(String[] args) {
        System.out.println("=== Widening Casting (implicit) ===");
        // smaller type to larger type - automatic
        int smallNum = 42;
        long biggerNum = smallNum;          // int -> long
        float decimalVal = biggerNum;       // long -> float
        double largeDecimal = decimalVal;   // float -> double
        System.out.println("int value: " + smallNum);
        System.out.println("long value: " + biggerNum);
        System.out.println("float value: " + decimalVal);
        System.out.println("double value: " + largeDecimal);

        System.out.println("\n=== Narrowing Casting (explicit) ===");
        // larger type to smaller type - need explicit cast
        double piApprox = 3.14159;
        int truncated = (int) piApprox;           // double -> int (loses decimal)
        byte smallByte = (byte) truncated;        // int -> byte
        System.out.println("original double: " + piApprox);
        System.out.println("after (int) cast: " + truncated);
        System.out.println("after (byte) cast: " + smallByte);

        System.out.println("\n=== char to int casting ===");
        char letterX = 'X';
        int asciiCode = (int) letterX;
        System.out.println("char '" + letterX + "' has ASCII value: " + asciiCode);
    }
}
