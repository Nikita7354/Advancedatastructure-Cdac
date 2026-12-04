
public class Parttimefaculty extends Faculty {
	private int rate;
	private int hour;
	@Override
	public void getData() {
		super.getData();
		{
			System.out.println("enter rate=");
			rate= s.nextInt();
			System.out.println("enter hour=");
			hour = s.nextInt();
			
			 Salary = rate *hour;
		}
	}
	public void display () {
		super.display();
		{
			System.out.println("Rate ="+ rate + " Hour ="+ hour);
		}
	}
	

}
