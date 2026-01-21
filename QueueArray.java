import java.util.Arrays;

public class QueueArray {
    private int[] arr;
    private int front;
    private int rear;
    private int size;

    public QueueArray(int capacity) {
        arr = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) {
        if (size == arr.length) {
            resize();
        }
        rear = (rear + 1) % arr.length;
        arr[rear] = value;
        size++;
    }

    private void resize() {
        int newCapacity = arr.length * 2;
        int[] newArr = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(front + i) % arr.length];
        }
        arr = newArr;
        front = 0;
        rear = size - 1;
        System.out.println("Resized array to capacity: " + newCapacity);
    }

    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        int value = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return value;
    }

    public int peek() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    public void display() {
        System.out.print("Queue: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[(front + i) % arr.length] + " ");
        }
        System.out.println();
    }

    public int findMin() {
        if (size == 0) return -1;
        int min = arr[front];
        for (int i = 1; i < size; i++) {
            int val = arr[(front + i) % arr.length];
            if (val < min) min = val;
        }
        return min;
    }

    public int findMax() {
        if (size == 0) return -1;
        int max = arr[front];
        for (int i = 1; i < size; i++) {
            int val = arr[(front + i) % arr.length];
            if (val > max) max = val;
        }
        return max;
    }

    public static void main(String[] args) {
        QueueArray queue = new QueueArray(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40); // triggers resize

        queue.display();

        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Peek: " + queue.peek());

        queue.display();

        System.out.println("Min: " + queue.findMin());
        System.out.println("Max: " + queue.findMax());

        System.out.println("\n--- Time Complexity ---");
        System.out.println("Enqueue: O(1) amortized, O(n) when resizing");
        System.out.println("Dequeue: O(1)");
        System.out.println("Peek: O(1)");
        System.out.println("Find min/max: O(n)");
    }
}
