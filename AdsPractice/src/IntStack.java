import java.util.Scanner;

public class IntStack {

    private int arr[];
    int top = -1;

    public IntStack() {
        arr = new int[10];
        top = -1;
    }

    public IntStack(int s) {
        arr = new int[s];
        top = -1;
    }

    public boolean isEmpty() {
        if (top == -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull() {
        if (top == arr.length - 1) {
            return true;
        } else {
            return false;
        }
    }

    public void push(int n) {
        if (isFull()) {
            System.out.println("Overflow");
            return;
        }

        top = top + 1;
        arr[top] = n;
    }

    public int pop() {
        int d = -999;

        if (isEmpty()) {
            System.out.println("Underflow");
            return d;
        }

        d = arr[top];
        top = top - 1;

        return d;
    }

    public int peek() {
        int d = -999;

        if (isEmpty()) {
            return d;
        }

        return arr[top];
    }

    public static void main(String args[]) {

        IntStack st = new IntStack(25);
        Scanner sc = new Scanner(System.in);

        int e;

        do {

            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Exit");

            System.out.println("Enter a choice:");
            e = sc.nextInt();

            switch (e) {

                case 1: {
                    System.out.println("Enter number:");
                    int n = sc.nextInt();

                    st.push(n);
                    System.out.println("Push successful");
                    break;
                }

                case 2: {
                    System.out.println("Popped element = " + st.pop());
                    break;
                }

                case 3: {
                    System.out.println("Top element = " + st.peek());
                    break;
                }

                case 4: {
                    System.out.println("Exit");
                    break;
                }

                default: {
                    System.out.println("Invalid choice");
                }
            }

        } while (e != 4);

        sc.close();
    }
}