import java.util.Scanner;
import java.util.Stack;

public class Task4 {

    private static void insertAtBottom(Stack<Integer> stack, int item) {
        if (stack.isEmpty()) {
            stack.push(item);
            return;
        }
        int top = stack.pop();
        insertAtBottom(stack, item);
        stack.push(top);
    }

    public static void reverseStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int top = stack.pop();
        reverseStack(stack);
        insertAtBottom(stack, top);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        if (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] tokens = line.trim().split("\\s+");
            for (String token : tokens) {
                if (!token.isEmpty()) {
                    stack.push(Integer.parseInt(token));
                }
            }
        }

        reverseStack(stack);

        Stack<Integer> displayStack = new Stack<>();
        while (!stack.isEmpty()) {
            displayStack.push(stack.pop());
        }
        while (!displayStack.isEmpty()) {
            System.out.print(displayStack.pop() + " ");
        }
        System.out.println();

        scanner.close();
    }
}