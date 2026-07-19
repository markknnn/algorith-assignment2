import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        ArrayList<Integer> shelf = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int operation = scanner.nextInt();

            if (operation == 1) {
                int disk = scanner.nextInt();
                shelf.add(0, disk);
            } else if (operation == 2) {
                int disk = scanner.nextInt();
                shelf.add(disk);
            } else if (operation == 3) {
                if (!shelf.isEmpty()) {
                    System.out.print(shelf.remove(0) + " ");
                }
            } else if (operation == 4) {
                if (!shelf.isEmpty()) {
                    System.out.print(shelf.remove(shelf.size() - 1) + " ");
                }
            }
        }
        System.out.println();
        scanner.close();
    }
}