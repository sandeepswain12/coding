package datastructure.queue;

public class QueueImplArr {
    static int maxSize = 10, curSize = 0, start = -1, end = -1;
    static int[] arr = new int[maxSize];

    public static void push(int value) {
        if (curSize == maxSize) {
            System.out.println("Queue is full");
            return;
        }
        if (curSize == 0) {
            start = 0;
            end = 0;
        } else {
            end = (end + 1) % maxSize;
        }
        arr[end] = value;
        curSize++;
    }

    public static void pop() {
        if (curSize == 0) {
            System.out.println("Queue is empty");
            return;
        }
        if (curSize == 1) {
            start = -1;
            end = -1;
        } else {
            start = (start + 1) % maxSize;
        }
        curSize--;
    }

    public static int top() {
        if (curSize == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[start];
    }

    public static int size() {
        return curSize;
    }
    public static void retrieve() {
        if (curSize == 0) {
            System.out.println("Queue is empty");
            return;
        }

        int count = 0;
        int i = start;

        while (count < curSize) {
            System.out.print(arr[i] + " ");
            i = (i + 1) % maxSize; // wrap around if needed
            count++;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(90);
        push(20);
        push(60);
        push(80);
        push(50);

        System.out.println(top()); // 10
        pop();
        System.out.println(top()); // 20
        retrieve();
    }
}
