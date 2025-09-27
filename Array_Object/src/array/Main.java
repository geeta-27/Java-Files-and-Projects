package array;
class student
{
	int rollno;
	String name;
	float marks;
}                          // In C-Programming we call it as Structures
public class Main {
	public static void main(String[] args) {
		student s1=new student();
		s1.rollno=1;
		s1.name="Geetu";
		s1.marks=78.98f;
		
		student s2=new student();
		s2.rollno=2;
		s2.name="Geeta";
		s2.marks=80.64f;
		
		student students[]=new student[2];
		students[0]=s1;
		students[1]=s2;
		
		for(int i=0;i<students.length;i++)
		{
			System.out.println(students[i].rollno+" "+students[i].name+" "+students[i].marks);
		}
		
	}

}
