package Exercise39;

import java.lang.reflect.*;

public class ReflectionDemo {

    public static void main(String[] args) {
        // create a Student instance
        Student pupil = new Student("John", "Doe", 42);
        pupil.department = "Computer Science";
        pupil.gpa = 3.7;

        // get the Class object
        Class<?> studentClass = pupil.getClass();

        System.out.println("=== Inspecting Class: " + studentClass.getName() + " ===");

        // --- fields ---
        System.out.println("\n--- Fields ---");
        Field[] allFields = studentClass.getDeclaredFields();
        for (Field f : allFields) {
            int modifiers = f.getModifiers();
            System.out.printf("  %s %s %s (modifiers: %s)%n",
                    Modifier.toString(modifiers),
                    f.getType().getSimpleName(),
                    f.getName(),
                    modifiers);

            // try to read field value
            try {
                f.setAccessible(true); // bypass private access
                Object value = f.get(pupil);
                System.out.println("    -> Value: " + value);
            } catch (IllegalAccessException ex) {
                System.out.println("    -> Cannot access");
            }
        }

        // --- methods ---
        System.out.println("\n--- Methods ---");
        Method[] allMethods = studentClass.getDeclaredMethods();
        for (Method m : allMethods) {
            System.out.printf("  %s %s(",
                    m.getReturnType().getSimpleName(),
                    m.getName());

            // print parameter types
            Parameter[] params = m.getParameters();
            for (int i = 0; i < params.length; i++) {
                System.out.print(params[i].getType().getSimpleName() + " " + params[i].getName());
                if (i < params.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(")");

            // invoke the public getFullName method
            if (m.getName().equals("getFullName") && m.getParameterCount() == 0) {
                try {
                    String result = (String) m.invoke(pupil);
                    System.out.println("    -> Invoked getFullName(): " + result);
                } catch (Exception ex) {
                    System.out.println("    -> Invocation error: " + ex.getMessage());
                }
            }

            // invoke private method
            if (m.getName().equals("computeScholarshipEligibility")) {
                try {
                    m.setAccessible(true);
                    double scholarship = (double) m.invoke(pupil);
                    System.out.println("    -> Invoked private computeScholarshipEligibility(): $" + scholarship);
                } catch (Exception ex) {
                    System.out.println("    -> Cannot invoke private: " + ex.getMessage());
                }
            }
        }

        // --- constructors ---
        System.out.println("\n--- Constructors ---");
        Constructor<?>[] constructors = studentClass.getDeclaredConstructors();
        for (Constructor<?> c : constructors) {
            System.out.printf("  %s(", studentClass.getSimpleName());
            Class<?>[] paramTypes = c.getParameterTypes();
            for (int i = 0; i < paramTypes.length; i++) {
                System.out.print(paramTypes[i].getSimpleName());
                if (i < paramTypes.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(")");
        }

        // --- superclass & interfaces ---
        System.out.println("\n--- Superclass ---");
        System.out.println("  " + studentClass.getSuperclass().getName());

        System.out.println("\n--- Interfaces ---");
        for (Class<?> iface : studentClass.getInterfaces()) {
            System.out.println("  " + iface.getName());
        }
        if (studentClass.getInterfaces().length == 0) {
            System.out.println("  (none)");
        }
    }
}
