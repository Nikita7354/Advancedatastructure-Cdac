import java.util.Scanner;

public class Charqueue {
		private char arr[];
		private int front, rear;
		
		public Charqueue() {
			arr=new char[10];
			front = rear=-1;
			
		}
		public Charqueue(int s) {
			arr = new char[s];
			front = rear=-1;
			
		}
		public boolean isFull() {
			if(rear == arr.length-1) {
				return true;
				
			}else {
				return false;
			}
		}
		public boolean isEmpty() {
			if((front==-1)||(front == rear+1)) {
				return true;
			}else {
				return false;
			}
		}
		public void insert(char d) {
			if(isFull()) {
				System.out.println("overflow...");
				return ;
			}
			if(front==-1) front=0;
			rear=rear+1;
			arr[rear]=d;
			return ;
		}
		public char del() {
			if(isEmpty()) return 'k';
			char d= arr[front];
			front = front+1;
			return d;
		}

	public static void main(String args[]) {
		Charqueue q= new Charqueue();
		Scanner sc = new Scanner(System.in);

	    int e;

	    do {

	        System.out.println("\n1. insert");
	        System.out.println("2. delete");
	        System.out.println("3. empty");
	        System.out.println("4. full");
	        System.out.println("5.  Exit");

	        System.out.println("Enter a choice:");
	        e = sc.nextInt();

	        switch (e) {

	            case 1: {
	                System.out.println("Enter element :");
	                char d= sc.next().charAt(0);

	                q.insert(d);
	                System.out.println("insert successful");
	                break;
	            }

	            case 2: {
	                System.out.println("delete element = " + q.del());
	                break;
	            }

	            case 3: {
	                System.out.println("empty = " + q.isEmpty());
	                break;
	            }
	            case 4:{
	            	System.out.println("full = "+ q.isFull());
	            }

	            case 5: {
	                System.out.println("Exit");
	                break;
	            }

	            default: {
	                System.out.println("Invalid choice");
	            }
	        }

	    } while (e != 5);

	    sc.close();
	}
	}



