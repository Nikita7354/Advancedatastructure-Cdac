
public class Student {
  public int Rollno;
  public static int percentage;
  
  public void student(){
	  
  }

public Student(int rollno, int percentage) {
	super();
	Rollno = rollno;
	this.percentage = percentage;
}
  public void show() {
	  System.out.println("information of student:\n" + "Rollno ="+ Rollno + "percentage =" + percentage);
  }

}
