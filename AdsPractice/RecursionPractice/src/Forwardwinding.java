
public class Forwardwinding {
	public static void main(String args[]) {
		fun(1);
	}
	static void fun(int n) {
		if(n>5)
			return;
		System.out.println(n);//forward winding
		fun(n+1);
		System.out.println(n);//backward winding
		return;
	}

}
