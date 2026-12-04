
public class Fulltimefaculty extends Faculty {
	private int basic;
	private int allowance;
	 public void getData() {
		 super.getData();
		 {
			 System.out.println("enter Basic=");
			 basic= s.nextInt();
			 System.out.println("enter alloawance=");
			 allowance= s.nextInt();
			 
			 Salary =basic * allowance;
		 }
	 }
	 
	 public void display() {
		 super.display();
		 {
			 System.out.println("Basic =" +  basic+" " + "allowance="+ allowance);
		 }
	 }

}
			 
			 
	

	


