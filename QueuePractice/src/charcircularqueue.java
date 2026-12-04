import java.util.Scanner;

public class charcircularqueue {
		private char arr[];
		private int front , rear;
		public charcircularqueue() {
			arr= new char[10];
			front = rear =-1;
		}
		public charcircularqueue(char s) {
			arr= new char[s];
			front = rear =-1;
		}
		public boolean isFull() {
			if((front==0 && rear==arr.length-1) || (front ==rear +1)) {
				return true;
			}else {
				return false;
			}
		}
			public void insert(char d) {
				if(isFull()){
					return ;
			}if(front==-1) {
				front=0;
			}
				if(rear==arr.length-1) {
				rear=0;
			}
				else {
				rear=rear+1;
				arr[rear]=d;
			}
		}
			public boolean isEmpty() {
				if(front ==-1) {
					return true;
				}else {
					return false;
				}
			}
			public char del() {
				if(isEmpty()) return 'l';
				char d= arr[front];
				if(front==rear)
					front=rear=-1;
				else if(front==arr.length-1)
					front=0;
				else
					front=front+1;
			
			return d;
			}
			
				public static void main(String args[]) {
					
					charcircularqueue cq= new charcircularqueue();
					Scanner sc= new Scanner(System.in);
					int e;
					char d;
					
					do {
						System.out.println("\n 1.insert=");
						System.out.println("2.delete=");
						System.out.println("3.Empty=");
						System.out.println("4.Full=");
						
						System.out.println("enter you choice");
						e=sc.nextInt();
						switch(e) {
						case 1:{
							System.out.println("enter a no..");
							d=sc.next().charAt(0);
							cq.insert(d);
							System.out.println("inserted successfully..");
							break;
						}
				        case 2: {
				            System.out.println("delete element = " + cq.del());
				            break;
				        }

				        case 3: {
				            System.out.println("empty = " + cq.isEmpty());
				            break;
				        }
				        case 4:{
				        	System.out.println("full = "+ cq.isFull());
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




					



	

		




