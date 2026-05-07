import java.util.*;

public class BerkeleyAlgorithm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of clients: ");
        int n = sc.nextInt();

        double[] time = new double[n + 1];

        // Master time
        System.out.print("Enter master clock time: ");
        time[0] = sc.nextDouble();

        // Client times
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter time of client " + i + ": ");
            time[i] = sc.nextDouble();
        }

        // Step 1: Calculate average
        double sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += time[i];
        }

        double avg = sum / (n + 1);

        System.out.println("\nAverage Time: " + avg);

        // Step 2: Calculate adjustments
        System.out.println("\nClock Adjustments:");

        for (int i = 0; i <= n; i++) {
            double adjustment = avg - time[i];

            if (i == 0)
                System.out.println("Master adjustment: " + adjustment);
            else
                System.out.println("Client " + i + " adjustment: " + adjustment);
        }

        sc.close();
    }
}