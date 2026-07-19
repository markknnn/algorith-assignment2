import java.util.ArrayList;

public class Task5 {

    public static int countStudentsUnableToEat(int[] studentsArray, int[] samsasArray) {
        ArrayList<Integer> queue = new ArrayList<>();
        ArrayList<Integer> stack = new ArrayList<>();

        for (int student : studentsArray) {
            queue.add(student);
        }

        for (int samsa : samsasArray) {
            stack.add(samsa);
        }

        int count = 0;
        while (!queue.isEmpty() && count < queue.size()) {
            if (queue.get(0).equals(stack.get(0))) {
                queue.remove(0);
                stack.remove(0);
                count = 0;
            } else {
                int student = queue.remove(0);
                queue.add(student);
                count++;
            }
        }

        return queue.size();
    }

    public static void main(String[] args) {
        int[] students1 = {1, 1, 0, 0};
        int[] samsas1 = {0, 1, 0, 1};
        System.out.println("Output 1: " + countStudentsUnableToEat(students1, samsas1));

        int[] students2 = {1, 1, 1, 0, 0, 1};
        int[] samsas2 = {1, 0, 0, 0, 1, 1};
        System.out.println("Output 2: " + countStudentsUnableToEat(students2, samsas2));
    }
}