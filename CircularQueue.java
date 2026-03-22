import java.util.Scanner;
public class CircularQueue {
    static int[] queue = new int[5];
    static int front = -1;
    static int rear = -1;
    static void enqueue(int value) {
        if ((rear + 1) % queue.length == front) {
            System.out.println("Queue Overflow");
            return;
        }
        if (front == -1)
            front = 0;
        rear = (rear + 1) % queue.length;
        queue[rear] = value;
        System.out.println(value + " inserted");
    }
    static void dequeue() {
        if (front == -1) {
            System.out.println("Queue Underflow");
            return;
        }
        System.out.println("Deleted element: " + queue[front]);
        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % queue.length;
        }
    }
    static void display() {
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Queue elements are:");
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % queue.length;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice, value;
        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    enqueue(value);
                    break;
                case 2:
                    dequeue();
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }
}