import java.util.EmptyStackException;

public class Stack {
    private static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node top;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(int data) {
        top = new Node(data, top);
    }

    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        int poppedData = top.data;
        top = top.next;
        return poppedData;
    }

    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }


    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack kosong.");
            return;
        }

        System.out.print("Stack (Top ke Bottom): ");
        for (Node current = top; current != null; current = current.next) {
            System.out.print(current.data + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.printStack(); // Output: 30 -> 20 -> 10 -> null

        System.out.println("Elemen teratas (peek): " + stack.peek());

        int dihapus = stack.pop();
        System.out.println("Elemen dihapus (pop) : " + dihapus);
        stack.printStack(); // Output: 20 -> 10 -> null
    }
}