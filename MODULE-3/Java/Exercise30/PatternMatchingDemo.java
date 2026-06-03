package Exercise30;

// base class hierarchy for demonstration
abstract class Animal {
    abstract String sound();
}

class Canine extends Animal {
    @Override
    String sound() { return "Bark"; }

    void fetch() {
        System.out.println(">> Canine is fetching the ball...");
    }
}

class Feline extends Animal {
    @Override
    String sound() { return "Meow"; }

    void purr() {
        System.out.println(">> Feline is purring...");
    }
}

class Reptile extends Animal {
    @Override
    String sound() { return "Hiss"; }

    void bask() {
        System.out.println(">> Reptile is basking in the sun...");
    }
}

public class PatternMatchingDemo {

    // old-style instanceof (pre-Java 16)
    static void oldWay(Animal creature) {
        if (creature instanceof Canine) {
            Canine dog = (Canine) creature;
            dog.fetch();
        } else if (creature instanceof Feline) {
            Feline cat = (Feline) creature;
            cat.purr();
        } else if (creature instanceof Reptile) {
            Reptile lizard = (Reptile) creature;
            lizard.bask();
        }
    }

    // new pattern matching (Java 16+)
    static void newWay(Animal creature) {
        if (creature instanceof Canine c) {
            // c is already pattern-matched, no cast needed
            c.fetch();
        } else if (creature instanceof Feline f) {
            f.purr();
        } else if (creature instanceof Reptile r) {
            r.bask();
        }
    }

    // using pattern matching with && conditions
    static void checkAndAct(Object obj) {
        if (obj instanceof String s && s.length() > 5) {
            System.out.println("Long string: " + s.toUpperCase());
        } else if (obj instanceof Integer i && i > 100) {
            System.out.println("Large number: " + (i * 2));
        } else {
            System.out.println("Other object: " + obj);
        }
    }

    public static void main(String[] args) {
        Canine myDog = new Canine();
        Feline myCat = new Feline();
        Reptile myLizard = new Reptile();

        System.out.println("=== Old Way ===");
        oldWay(myDog);
        oldWay(myCat);

        System.out.println("\n=== New Pattern Matching Way ===");
        newWay(myLizard);
        newWay(myCat);

        System.out.println("\n=== Pattern Matching with Conditions ===");
        checkAndAct("Hello World");
        checkAndAct(250);
        checkAndAct(50);
        checkAndAct("Hi");
    }
}
