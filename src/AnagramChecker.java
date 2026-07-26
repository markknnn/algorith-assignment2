import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String word1 = scanner.next();
        String word2 = scanner.next();

        if (checkAnagrams(word1, word2)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static boolean checkAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();

        // Простая сортировка пузырьком для первого слова
        for (int i = 0; i < chars1.length - 1; i++) {
            for (int j = 0; j < chars1.length - 1 - i; j++) {
                if (chars1[j] > chars1[j + 1]) {
                    char temp = chars1[j];
                    chars1[j] = chars1[j + 1];
                    chars1[j + 1] = temp;
                }
            }
        }

        // Простая сортировка пузырьком для второго слова
        for (int i = 0; i < chars2.length - 1; i++) {
            for (int j = 0; j < chars2.length - 1 - i; j++) {
                if (chars2[j] > chars2[j + 1]) {
                    char temp = chars2[j];
                    chars2[j] = chars2[j + 1];
                    chars2[j + 1] = temp;
                }
            }
        }

        // Сравнение отсортированных массивов
        for (int i = 0; i < chars1.length; i++) {
            if (chars1[i] != chars2[i]) {
                return false;
            }
        }

        return true;
    }
}