package exercise3;

public class Exercise3Test {
    public static void main(String[] args) {
        LinkedQueue<Integer> Q1 = new LinkedQueue<>();
        LinkedQueue<Integer> Q2 = new LinkedQueue<>();

        Q1.enqueue(1);
        Q1.enqueue(2);
        Q1.enqueue(3);

        Q2.enqueue(4);
        Q2.enqueue(5);
        Q2.enqueue(6);

        System.out.println("Exercise 3 - Concatenate(Q2)");
        System.out.println("------------------------------------");

        System.out.print("Q1 before concatenate: ");
        Q1.printQueue();

        System.out.print("Q2 before concatenate: ");
        Q2.printQueue();

        Q1.concatenate(Q2);

        System.out.print("\nQ1 after concatenate: ");
        Q1.printQueue();

        System.out.print("Q2 after concatenate: ");
        Q2.printQueue();

        System.out.println("\nQ1 size: " + Q1.size());
        System.out.println("Q2 size: " + Q2.size());
        System.out.println("Q2 is empty: " + Q2.isEmpty());
    }
}