import java.util.Scanner;

class Stopwatch {
  
    private long startTime = 0;
    private long elapsedTime = 0;
    private boolean running = false;   

    public void start() {    
        if (!running) {
            startTime = System.currentTimeMillis();
            running = true;
            System.out.println("Stopwatch Started...");
        } else {
            System.out.println("Already running!");
        }
    }

    public void stop() {
        if (running) {
            elapsedTime += System.currentTimeMillis() - startTime;
            running = false;
            System.out.println("Stopwatch Stopped...");
        } else {
            System.out.println("Stopwatch is not running!");
        }
    }

    public void reset() {
        startTime = 0;
        elapsedTime = 0;
        running = false;
        System.out.println("Stopwatch Reset.");
    }

    public void display() {
        long time;
        if (running) {
            time = elapsedTime + (System.currentTimeMillis() - startTime);
        } else {
            time = elapsedTime;
        }
        System.out.println("Elapsed Time: " + time + " ms");
    }
}

public class StopwatchApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stopwatch sw = new Stopwatch();

        int choice;

        do {
            System.out.println("\n--- STOPWATCH MENU ---");
            System.out.println("1. Start");
            System.out.println("2. Stop");
            System.out.println("3. Display Time");
            System.out.println("4. Reset");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sw.start();
                    break;

                case 2:
                    sw.stop();
                    break;

                case 3:
                    sw.display();
                    break;

                case 4:
                    sw.reset();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
