
public class power {
	public static void main(String args[]) {
		System.out.println(power(5,4));
	}
	 static int power(int a, int p) {
		if(p==0)
			return 1;
		return a*power(a,p-1);
	}

}
