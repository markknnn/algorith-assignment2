import java.util.Scanner;

// TASK 1: SUM OF SQUARES

class Task1 {
    /*
     * Formula: 1^2 + 2^2 + ... + n^2
     * * Time Complexity: O(n)
     * Explanation: The function makes exactly n recursive calls, decreasing n by 1 each time
     * until it reaches the base case (n == 1). Each call performs O(1) constant time operations.
     */
    public static int sumOfSquares(int n) {
        if (n == 1) {
            return 1;
        }
        return (n * n) + sumOfSquares(n - 1);
    }

    public static void run() {
        int n = 4;
        System.out.println("Input: n = " + n);
        System.out.println("Output: 1^2 + 2^2 + 3^2 + 4^2 = " + sumOfSquares(n)); // Expected: 30
        System.out.println();
    }
}

// TASK 2: SUM OF ARRAY ELEMENTS

class Task2 {
    /*
     * * Time Complexity: O(n)
     * Explanation: The function processes one element per recursive step, decrementing n until it reaches 0.
     * It executes exactly n recursive calls, leading to linear time complexity.
     */
    public static int sumOfArray(int[] arr, int n) {
        if (n <= 0) {
            return 0;
        }
        return arr[n - 1] + sumOfArray(arr, n - 1);
    }

    public static void run() {
        int[] arr = {2, 4, 6, 8, 10};
        int n = 3;
        System.out.println("Input Array: [2, 4, 6, 8, 10], n = " + n);
        System.out.println("Output: " + sumOfArray(arr, n)); // Expected: 12
        System.out.println();
    }
}

// TASK 3: SUM OF POWERS

class Task3 {
    /*
     * Formula: b^0 + b^1 + b^2 + ... + b^n
     * * Time Complexity: O(n^2)
     * Explanation: The sum function makes n recursive calls. Inside each call, the recursive power(b, n)
     * helper method is called, which takes O(n) time. Therefore, the total time complexity is O(n * n) = O(n^2).
     */
    public static int sumOfPowers(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return power(b, n) + sumOfPowers(b, n - 1);
    }

    private static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    public static void run() {
        int b = 4;
        int n = 3;
        System.out.println("Input: b = " + b + ", n = " + n);
        System.out.println("Output: 4^0 + 4^1 + 4^2 + 4^3 = " + sumOfPowers(b, n)); // Expected: 85
        System.out.println();
    }
}


// TASK 4: REVERSE SEQUENCE

class Task4 {
    /*
     * Note: Forbidden to declare arrays and use loops (even for input).
     * * Time Complexity: O(N)
     * Explanation: The method reads one integer per call and makes exactly N recursive calls.
     * Elements are stored in the execution stack and printed on the "unwinding" phase of the recursion.
     */
    public static void printReverseSequence(Scanner scanner, int remaining) {
        if (remaining <= 0) {
            return;
        }
        int currentElement = scanner.nextInt();
        printReverseSequence(scanner, remaining - 1);
        System.out.print(currentElement + " ");
    }

    public static void run(Scanner scanner) {
        System.out.print("Enter N: ");
        if (scanner.hasNextInt()) {
            int totalElements = scanner.nextInt();
            printReverseSequence(scanner, totalElements);
        }
        System.out.println();
    }
}


// MAIN:

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Task1.run();

        Task2.run();

        Task3.run();

        Task4.run(scanner);

        scanner.close();
    }
}