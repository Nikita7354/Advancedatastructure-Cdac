
public class CollegeStudent extends Student {
	 public int Rollno;
	 public float percentage;
	public int semester;
	
	public void Collegestudent() {}

	public CollegeStudent(int rollno, int percentage , int semester) {
		super(rollno, percentage);
	Rollno= rollno;
	percentage = percentage;
	semester =semester;
	
	}
	@Override
	public void show() {
		System.out.println("information of student:\n" + "Rollno ="+ Rollno + "percentage =" + percentage +" semester="+ semester);
	  }


}
