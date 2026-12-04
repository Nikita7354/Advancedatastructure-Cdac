
public class Xyz {
	public static void main(String args[]) {
		Fulltimefaculty f1 = new Fulltimefaculty();
		Fulltimefaculty f2= new Fulltimefaculty();
		
		//System.out.print(" enter basic ");
		//System.out.println(" enter allowance");
		f1.getData();
		//System.out.print(" enter basic ");
		//System.out.println(" enter allowance");
		f2.getData();
	
		Parttimefaculty p1= new Parttimefaculty();
		p1.getData();
	//	System.out.println(" enter a Rate");
		//System.out.println(" enter a Hour");
		Parttimefaculty p2= new Parttimefaculty();
		p2.getData();
		//System.out.println(" enter a Rate");
		//System.out.println(" enter a Hour");
		
	 System.out.println(" Full time details");
		
		f1.display();
		System.out.println("......");
		
		f2.display();
		System.out.println("......");
		
		System.out.println("Parttime details");
		
		 p1.display();
		 System.out.println("......");
		 

		 p2.display();
		 System.out.println("......");
		 
		 
		
		
		
	}
	

}
