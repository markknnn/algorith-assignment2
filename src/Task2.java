import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        int q = scanner.nextInt();
        for (int i = 0; i < q; i++) {
            String type = scanner.next();
            if (type.equalsIgnoreCase("Insert")) {
                int index = scanner.nextInt();
                int value = scanner.nextInt();
                if (index >= 0 && index <= list.size()) {
                    list.add(index, value);
                }
            } else if (type.equalsIgnoreCase("Delete")) {
                int index = scanner.nextInt();
                if (index >= 0 && index < list.size()) {
                    list.remove(index);
                }
            }
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : " "));
        }
        System.out.println();

        scanner.close();
    }
}