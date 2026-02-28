import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        // Create thread pool with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit 6 tasks
        for (int i = 1; i <= 6; i++) {
            executor.submit(new Task(i));
        }

        // Shutdown executor properly
        executor.shutdown();

        System.out.println("All tasks submitted.");
    }
}
