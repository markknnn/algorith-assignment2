import java.util.Scanner;

public class ShippingCapacity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = scanner.nextInt();
        int[] weights = new int[count];

        for (int i = 0; i < count; i++) {
            weights[i] = scanner.nextInt();
        }

        int days = scanner.nextInt();

        int result = findCapacity(weights, days);
        System.out.println(result);
    }

    public static int findCapacity(int[] weights, int days) {
        int low = 0;
        int high = 0;

        for (int w : weights) {
            if (w > low) {
                low = w;
            }
            high += w;
        }

        int minCapacity = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canShip(weights, days, mid)) {
                minCapacity = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return minCapacity;
    }

    private static boolean canShip(int[] weights, int days, int capacity) {
        int requiredDays = 1;
        int currentSum = 0;

        for (int w : weights) {
            if (currentSum + w > capacity) {
                requiredDays++;
                currentSum = w;
            } else {
                currentSum += w;
            }
        }

        return requiredDays <= days;
    }
}