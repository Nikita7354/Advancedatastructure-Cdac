
public class SchoolStudent extends Student{
	public int Classname;
	
	public void SchoolStudent() {}

	public SchoolStudent(int classname) {
	     super(classname,  percentage);
		Classname = classname;
	}
	
	@Override
	public void show() {
		System.out.println("information of student:\n" + "Rollno ="+ Rollno + "percentage =" + percentage +" Classname="+ Classname );
	  }


}
