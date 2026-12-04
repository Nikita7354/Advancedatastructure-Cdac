import java.util.*;
public class Result {
	public static void main (String args[]) {
		Scanner s= new Scanner (System.in);
		Student student[]= new Student[5];
		for(int i=0; i<2; i++) {
			System.out.println("enter college student details");
			System.out.println("enter rollno..");
			int Rollno= s.nextInt();
			System.out.println("enter semester..");
			int semester = s.nextInt();
			System.out.println("enter percentage...");
			int percentage= s.nextInt();
			
			student[i]= new CollegeStudent(semester, Rollno, percentage);
		}
		
		for(int i=2; i<=4; i++) {
			System.out.println("enter details of Schoolstudent..");
			System.out.println("enter rollno...");
			int Rollno= s.nextInt();
			System.out.println("enter classname....");
			int classname = s.nextInt();
			System.out.println("enter percentage...");
			int percentage= s.nextInt();
			
			student[i]= new SchoolStudent(Rollno);
			
			
			
		}
		for(int i= 0; i <student.length; i++) {
			System.out.println("Student details are....");
			student[i].show();
			System.out.println();
		}
		System.out.println("enter  a roll no of student");
		int r= s.nextInt();
		boolean  found =false;
		for(int i=0; i<student.length; i++) {
			if(student[i].Rollno==r) {
				found = true;
				if(student[i] instanceof SchoolStudent) {
					System.out.println("Rollno="+ r + " belongs to school student");
				}else {
					System.out.println("Rollno="+ r + " belongs to college student");
				}
				break;
				
			}
		}
		if(!found) {
			System.out.println("Roll no does not belong to Students");
		}
		 int count =0;
		 for(int i=0; i<student.length; i++) {
			 if(student[i].percentage>75) {
				 count++;
			 }
			 
		 }

		 System.out.println("No of students having above A grade "+ count);
		
		
		
				
				
			}
			
		
	}
	


