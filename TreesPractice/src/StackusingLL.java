
public class StackusingLL {

	    // Node class
	    class intNode {
	        int data;
	        intNode next;

	        intNode(int d) {
	            data = d;
	            next = null;
	        }
	    }

	    intNode top = null;

	    // PUSH
	    void push(int data) {

	        intNode newNode = new intNode(data);

	        newNode.next = top;
	        top = newNode;

	        System.out.println(data + " pushed");
	    }

	    void pop() {

	        if (top == null) {
	            System.out.println("Stack Underflow");
	            return;
	        }

	        System.out.println(top.data + " popped");

	        top = top.next;
	    }

	  
	    void peek() {

	        if (top == null) {
	            System.out.println("Stack is empty");
	        } else {
	            System.out.println("Top = " + top.data);
	        }
	    }

	    // DISPLAY
	    void display() {

	        if (top == null) {
	            System.out.println("Stack is empty");
	            return;
	        }

	        intNode temp = top;

	        while (temp != null) {
	            System.out.println(temp.data);
	            temp = temp.next;
	        }
	    }

	    public static void main(String[] args) {

	        StackusingLL s = new StackusingLL();

	        s.push(10);
	        s.push(20);
	        s.push(30);

	        System.out.println("\nStack:");
	        s.display();

	        s.peek();

	        s.pop();

	        System.out.println("\nAfter pop:");
	        s.display();
	    }
	}


