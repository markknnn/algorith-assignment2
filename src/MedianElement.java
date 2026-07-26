import java.util.Scanner;

public class MedianElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int median = calculateMedian(numbers);
        System.out.println(median);
    }

    public static int calculateMedian(int[] array) {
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

        int middleIndex = array.length / 2;
        return array[middleIndex];
    }
}