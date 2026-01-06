import java.io.IOException;

/**
 * The main entry point for the sculpture sales simulation application.
 * This class runs the application and simulates the process of purchasing, selling, and replenishing sculptures.
 */
public class Main {
    /**
     * The main entry point for the simulation.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        try {
            SculptureApp app = new SculptureApp();
            app.loadFromCSV("C:\\Users\\rasha\\IdeaProjects\\FirstAssignment\\src\\list.csv");

            System.out.println("=== INITIAL STOCK ===");
            app.printStatus();

            app.initialPurchase();
            System.out.println("\n=== AFTER INITIAL PURCHASE ===");
            app.printStatus();
            app.simulateMonth(1);

            System.out.println("\n=== MONTH 2 ===");
            app.replenishStock();
            app.printStatus();
            app.simulateMonth(2);

            System.out.println("\n=== MONTH 3 ===");
            app.replenishStock();
            app.printStatus();
            app.simulateMonth(3);

        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
}
