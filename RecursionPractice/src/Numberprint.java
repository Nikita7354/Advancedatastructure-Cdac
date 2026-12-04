
public class Numberprint {
public static void main(String args[]) {
	displayR(2634);
	
}
public static void displayR(int n) {
	if(n/10==0) {
		System.out.println(n);
		return;
	}
	System.out.println(n%10);
	displayR(n/10);
}
}
