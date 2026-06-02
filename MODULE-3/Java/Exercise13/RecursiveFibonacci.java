import java.util.Scanner;

public class RecursiveFibonacci {

    // recursive method to find nth fibonacci number
    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many Fibonacci numbers to print? ");
        int count = sc.nextInt();

        System.out.println("Fibonacci Series (" + count + " terms):");
        for (int i = 0; i < count; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();

        sc.close();
    }
}
