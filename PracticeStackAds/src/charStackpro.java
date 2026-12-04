import java.util.Scanner;

public class charStackpro {

    private char arr[];
    int top = -1;

    public charStackpro() {
        arr = new char[10];
        top = -1;
    }

    public charStackpro(int s) {
        arr = new char[s];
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

    public void push(char n) {
        if (isFull()) {
            System.out.println("Overflow");
            return;
        }

        top = top + 1;
        arr[top] = n;
    }

    public char  pop() {
        char d = '\0';

        if (isEmpty()) {
            System.out.println("Underflow");
            return d;
        }

        d = arr[top];
        top = top - 1;

        return d;
    }

    public char peek() {
        char d = '\0';

        if (isEmpty()) {
            return d;
        }

        return arr[top];
    }

    public static void main(String args[]) {

        charStackpro st = new charStackpro(25);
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
                    System.out.println("Enter Character:");
                    char n = sc.next().charAt(0);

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