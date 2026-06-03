package Exercise38;

/*
 * DecompileDemo.java
 *
 * This file explores the concept of decompilation:
 *
 * Decompilation is the reverse process of compilation.
 * While javac converts .java source into .class bytecode,
 * decompilers attempt to reconstruct Java source from .class files.
 *
 * Key concepts:
 * - .class files can be decompiled because bytecode retains
 *   most of the original semantic information
 * - Tools like CFR, Procyon, JD-GUI, and Fernflower can decompile
 * - Decompilation is possible because:
 *   1. Method names, field names, and class names are preserved
 *   2. Type information is mostly retained in the constant pool
 *   3. Control flow can be reconstructed from bytecode patterns
 * - Information typically LOST during compilation:
 *   - Comments and annotations (unless retention=CLASS/RUNTIME)
 *   - Local variable names (optional in debug info)
 *   - Generic type information (partially, via Signature attribute)
 *   - Code formatting and structure
 *
 * To decompile this class:
 *   javac DecompileDemo.java
 *   (use a decompiler like CFR: java -jar cfr.jar DecompileDemo.class)
 *
 * Protections against decompilation:
 *   - Obfuscation tools (ProGuard, Zelix KlassMaster)
 *   - Rename classes/methods/fields to meaningless names
 *   - Add opaque predicates and control flow flattening
 *   - String encryption
 */
public class DecompileDemo {

    private String username;
    private int accessLevel;

    public DecompileDemo(String name, int level) {
        this.username = name;
        this.accessLevel = level;
    }

    public String getGreeting() {
        return "Welcome, " + username + "!";
    }

    public boolean hasAdminAccess() {
        return accessLevel >= 5;
    }

    public String evaluateScore(int score) {
        if (score >= 90) {
            return "Excellent";
        } else if (score >= 70) {
            return "Good";
        } else if (score >= 50) {
            return "Average";
        } else {
            return "Needs Improvement";
        }
    }

    @Override
    public String toString() {
        return "User: " + username + " [Level: " + accessLevel + "]";
    }

    public static void main(String[] args) {
        DecompileDemo user = new DecompileDemo("Alice", 7);

        System.out.println(user.getGreeting());
        System.out.println("Admin: " + user.hasAdminAccess());
        System.out.println("Score 85: " + user.evaluateScore(85));
        System.out.println("Score 45: " + user.evaluateScore(45));
        System.out.println(user);
    }
}
