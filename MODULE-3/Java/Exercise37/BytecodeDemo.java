package Exercise37;

/*
 * BytecodeDemo.java
 *
 * This file demonstrates a simple Java class.
 * When compiled with 'javac', it produces BytecodeDemo.class
 * which contains Java bytecode instructions.
 *
 * Key bytecode concepts:
 * - .class files contain platform-independent bytecode
 * - The JVM interprets or JIT-compiles bytecode at runtime
 * - Use 'javap -c BytecodeDemo' to disassemble and view bytecode
 * - Bytecode consists of opcodes (like iconst_5, istore_1, iload_1, etc.)
 * - Each method has its own bytecode instruction sequence
 *
 * Common bytecode instructions you'll see in javap output:
 *   iconst_<n>   : push integer constant onto stack
 *   istore_<n>   : store int into local variable
 *   iload_<n>    : load int from local variable
 *   iadd         : add two integers
 *   bipush       : push byte value onto stack
 *   return       : return void from method
 *   ireturn      : return integer from method
 *   getstatic    : get static field from class
 *   invokevirtual: invoke instance method
 *   invokestatic : invoke static method
 */
public class BytecodeDemo {

    private int counter;

    // constructor - will show 'invokespecial <init>' in bytecode
    public BytecodeDemo(int startValue) {
        this.counter = startValue;
    }

    // simple arithmetic - shows iconst, istore, iload, iadd, ireturn
    public int computeSum(int a, int b) {
        int result = a + b;
        return result;
    }

    // conditional logic - shows if_icmpne, goto, etc.
    public String checkValue(int value) {
        if (value > 10) {
            return "Large";
        } else {
            return "Small";
        }
    }

    // loop - shows iload, if_icmplt, iinc, goto
    public int sumUpTo(int limit) {
        int total = 0;
        for (int i = 1; i <= limit; i++) {
            total += i;
        }
        return total;
    }

    // entry point - shows getstatic, ldc, invokevirtual
    public static void main(String[] args) {
        BytecodeDemo demo = new BytecodeDemo(5);
        System.out.println("Sum: " + demo.computeSum(10, 20));
        System.out.println("Check: " + demo.checkValue(15));
        System.out.println("Sum up to 5: " + demo.sumUpTo(5));
    }
}
