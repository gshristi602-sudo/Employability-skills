import java.util.Scanner;
public class MinHeap {
    static int[] heap = new int[100];
    static int size = 0;
    static void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap Overflow");
            return;
        }
        heap[size] = value;
        int i = size;
        size++;
        while (i > 0 && heap[(i - 1) / 2] > heap[i]) {
            int temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;

            i = (i - 1) / 2;
        }
    }
    static void display() {
        System.out.print("Heap elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            insert(value);
        }
        System.out.println("Min Heap:");
        display();
        sc.close();
    }
}