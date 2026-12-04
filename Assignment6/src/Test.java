import java.util.*;
public class Test {
	public static void main(String args[]) {
		Scanner s= new Scanner (System.in) ;
		Processor p;
		char choice;
		System.out.println("a.Factorial\t b.Circle\t c.Exit");
		System.out.println("enter a choice");
		choice = s.next().charAt(0);
		switch(choice) {
		case 'a':
			p= new Factorial();
			System.out.println("factorial ="+ p.process());
			break;
		}
		
	}

}
