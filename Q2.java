import java.util.Scanner;

public class Q2 {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        Node newHead = new Node(x);
        newHead.next = head;

        if (head != null) {
            head.prev = newHead;
        } else {
            tail = newHead;
        }
        head = newHead;

        Node newTail = new Node(y);
        newTail.prev = tail;

        if (tail != null) {
            tail.next = newTail;
        } else {
            head = newTail;
        }
        tail = newTail;

        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" ");
            }
            current = current.next;
        }

        System.out.println();

        current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) {
                System.out.print(" ");
            }
            current = current.prev;
        }

        System.out.println();
        sc.close();
    }
}