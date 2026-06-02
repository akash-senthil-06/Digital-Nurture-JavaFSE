public class OperatorPrecedence {
    public static void main(String[] args) {
        // demonstrating how Java evaluates expressions based on operator priority
        int a = 10;
        int b = 4;
        int c = 2;

        // expression 1: multiplication has higher precedence than addition
        int result1 = a + b * c;
        System.out.println("a + b * c  (with a=10, b=4, c=2)");
        System.out.println("  = 10 + (4*2) = " + result1);

        // expression 2: using parentheses overrides default precedence
        int result2 = (a + b) * c;
        System.out.println("(a + b) * c = " + result2);

        // expression 3: division and multiplication are left-to-right
        int result3 = a / b * c;
        System.out.println("a / b * c  (left-to-right)");
        System.out.println("  = (10/4)*2 = " + result3);

        // expression 4: modulo with arithmetic
        int result4 = a % b + c - b;
        System.out.println("a % b + c - b = (10%4) + 2 - 4 = " + result4);

        // expression 5: mixed with relational
        boolean flag = a + b > b * c;
        System.out.println("a + b > b * c  =>  " + (a+b) + " > " + (b*c) + "  =>  " + flag);
    }
}
