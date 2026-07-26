import java.util.Scanner;

public class KthSmallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int k = scanner.nextInt();

        int result = findKthElement(numbers, k);
        System.out.println(result);
    }

    public static int findKthElement(int[] array, int position) {
        // Пузырьковая сортировка
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        return array[position - 1];
    }
}