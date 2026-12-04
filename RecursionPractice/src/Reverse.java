import java.util.*;
public class Reverse {
	public static void reverse(String str, int index) {
		if(index<0)
			return;
		System.out.println(str.charAt(index));
		reverse(str, index-1);
	}
	public static void main(String args[]) {
		Scanner sc= new Scanner (System.in);
		System.out.println("enter a string ");
		String str = sc.nextLine();
		 reverse(str, str.length()-1);
		
	}

}
