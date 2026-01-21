public class DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void displayForward() {
        Node temp = head;
        System.out.print("Forward: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        Node temp = tail;
        System.out.print("Backward: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public void deleteFirst() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    public void deleteLast() {
        if (tail == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    public void deleteByValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) return;

        if (temp == head) {
            deleteFirst();
        } else if (temp == tail) {
            deleteLast();
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }

    public void deleteBeforeValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.prev == null) return;

        Node target = temp.prev;

        if (target == head) {
            deleteFirst();
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
    }

    public void deleteAfterValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) return;

        Node target = temp.next;

        if (target == tail) {
            deleteLast();
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
    }

    public int findMin() {
        if (head == null) return -1;

        int min = head.data;
        Node temp = head.next;

        while (temp != null) {
            if (temp.data < min) min = temp.data;
            temp = temp.next;
        }
        return min;
    }

    public int findMax() {
        if (head == null) return -1;

        int max = head.data;
        Node temp = head.next;

        while (temp != null) {
            if (temp.data > max) max = temp.data;
            temp = temp.next;
        }
        return max;
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);

        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(5);
        dll.insertAtEnd(50);

        dll.displayForward();
        dll.displayBackward();

        dll.deleteFirst();
        dll.deleteLast();

        dll.deleteByValue(20);

        dll.deleteBeforeValue(30);
        dll.deleteAfterValue(20);

        dll.displayForward();
        dll.displayBackward();

        System.out.println("Min: " + dll.findMin());
        System.out.println("Max: " + dll.findMax());

        System.out.println("\n--- Time Complexity ---");
        System.out.println("Insert at beginning: O(1)");
        System.out.println("Insert at end: O(1)");
        System.out.println("Delete first: O(1)");
        System.out.println("Delete last: O(1)");
        System.out.println("Delete by value: O(n)");
        System.out.println("Delete before/after value: O(n)");
        System.out.println("Find min: O(n)");
        System.out.println("Find max: O(n)");
    }
}
