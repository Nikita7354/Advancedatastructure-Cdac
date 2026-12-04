import java.util.*;
public class Faculty {
	private int FacultyId;
	protected float Salary;
	protected Scanner s= new Scanner (System.in);
	 public void getData() {
		 System.out.println("enter FacultyId");
		 FacultyId= s.nextInt();
		// Salary = s.nextFloat();
	 }
	 public void display() {
		 System.out.println("facultyid=" + FacultyId + " "+ "Salary=" + Salary );
	 }
	
	
	

}
