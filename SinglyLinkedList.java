import java.util.Scanner;
class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}
public class SinglyLinkedList {

    static ListNode head = null;

    static void insertAtBeginning(int x) {
        ListNode newNode = new ListNode(x);
        newNode.next = head;
        head = newNode;
    }
    static void insertAtEnd(int x) {
        ListNode newNode = new ListNode(x);
        if (head == null) {
            head = newNode;
        } else {
            ListNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }
    static void delete(int key) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == key) {
            head = head.next;
            return;
        }
        ListNode temp = head;

        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Element not found");
        } else {
            temp.next = temp.next.next;
        }
    }
    static void display() {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        insertAtBeginning(10);
        insertAtEnd(20);
        insertAtEnd(30);
        display();
        delete(20);
        display();
        sc.close();
    }
}