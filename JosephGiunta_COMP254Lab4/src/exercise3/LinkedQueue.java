package exercise3;

public class LinkedQueue<E> {

    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }
    }

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public LinkedQueue() {
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() {
        if (isEmpty())
            return null;
        return head.getElement();
    }

    public void enqueue(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty()) {
            head = newest;
        } else {
            tail.setNext(newest);
        }
        tail = newest;
        size++;
    }

    public E dequeue() {
        if (isEmpty())
            return null;
        E answer = head.getElement();
        head = head.getNext();
        size--;
        if (isEmpty()) {
            tail = null;
        }
        return answer;
    }

    public void concatenate(LinkedQueue<E> Q2) {
        if (Q2 == null || Q2.isEmpty()) {
            return;
        }

        if (this.isEmpty()) {
            this.head = Q2.head;
            this.tail = Q2.tail;
            this.size = Q2.size;
        } else {
            this.tail.setNext(Q2.head);
            this.tail = Q2.tail;
            this.size += Q2.size;
        }

        Q2.head = null;
        Q2.tail = null;
        Q2.size = 0;
    }

    public void printQueue() {
        Node<E> walk = head;
        while (walk != null) {
            System.out.print(walk.getElement() + " ");
            walk = walk.getNext();
        }
        System.out.println();
    }
}