import java.util.Scanner;

public class Circularqueue {
	public static void main(String args[]) {
		
		cirqueue cq= new cirqueue();
		Scanner sc= new Scanner(System.in);
		int d, e;
		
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
				d=sc.nextInt();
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




		


