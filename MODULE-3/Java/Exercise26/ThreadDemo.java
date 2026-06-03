package Exercise26;

// approach 1: extending Thread class
class NumberPrinter extends Thread {
    private String label;
    private int count;

    public NumberPrinter(String threadLabel, int maxCount) {
        this.label = threadLabel;
        this.count = maxCount;
    }

    @Override
    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println("[" + label + "] Count: " + i);
            try {
                Thread.sleep(300); // pause for 300ms
            } catch (InterruptedException ex) {
                System.err.println(label + " interrupted.");
            }
        }
        System.out.println("[" + label + "] finished.");
    }
}

// approach 2: implementing Runnable
class LetterEmitter implements Runnable {
    private String threadId;

    public LetterEmitter(String id) {
        this.threadId = id;
    }

    @Override
    public void run() {
        for (char ch = 'A'; ch <= 'E'; ch++) {
            System.out.println("[" + threadId + "] Letter: " + ch);
            try {
                Thread.sleep(400);
            } catch (InterruptedException ex) {
                System.err.println(threadId + " interrupted.");
            }
        }
        System.out.println("[" + threadId + "] done.");
    }
}

public class ThreadDemo {

    public static void main(String[] args) {
        System.out.println("Main thread starting...");

        // create and start thread by extending Thread
        NumberPrinter printerThread = new NumberPrinter("NumThread", 5);
        printerThread.start();

        // create and start thread by implementing Runnable
        LetterEmitter letterJob = new LetterEmitter("LetterThread");
        Thread runnableThread = new Thread(letterJob);
        runnableThread.start();

        // also create a simple thread with lambda (Java 8+)
        Thread quickTask = new Thread(() -> {
            for (int k = 0; k < 3; k++) {
                System.out.println("[QuickTask] Tick " + k);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ex) {
                    // ignore
                }
            }
        });
        quickTask.start();

        // wait for all threads to finish
        try {
            printerThread.join();
            runnableThread.join();
            quickTask.join();
        } catch (InterruptedException ex) {
            System.err.println("Main thread interrupted while waiting.");
        }

        System.out.println("Main thread exiting. All threads completed.");
    }
}
