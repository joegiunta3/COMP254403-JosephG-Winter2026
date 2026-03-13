package exercise2;

import java.util.Stack;

public class Exercise2Test {

    public static <E> void transfer(Stack<E> S, Stack<E> T) {
        while (!S.isEmpty()) {
            T.push(S.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> S = new Stack<>();
        Stack<Integer> T = new Stack<>();

        S.push(10);
        S.push(20);
        S.push(30);
        S.push(40);

        System.out.println("Exercise 2 - Transfer(S, T)");
        System.out.println("-----------------------------------");
        System.out.println("Original stack S: " + S);
        System.out.println("Original stack T: " + T);

        transfer(S, T);

        System.out.println("\nAfter transfer:");
        System.out.println("Stack S: " + S);
        System.out.println("Stack T: " + T);
        System.out.println("Top of T is now: " + T.peek());
    }
}