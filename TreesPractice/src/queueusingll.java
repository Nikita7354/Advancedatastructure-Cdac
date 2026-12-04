public class queueusingll {

    private int arr[];
    private int front, rear;

    public queueusingll() {
        arr = new int[10];
        front = -1;
        rear = -1;
    }

    public boolean isfull() {
        return rear == arr.length - 1;
    }

    public boolean isEmpty() {
        return front == -1 || front == rear + 1;
    }

    public void push(int d) {

        if (isfull()) {
            System.out.println("Overflow");
            return;
        }

        if (front == -1)
            front = 0;

        rear++;
        arr[rear] = d;
    }

    public int pop() {

        if (isEmpty())
            return -999;

        int d = arr[front];
        front++;

        return d;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String args[]) {

        queueusingll LL = new queueusingll();

        LL.push(10);
        LL.push(20);
        LL.push(30);

        LL.display();
        LL.pop();
        LL.display();
    }
}