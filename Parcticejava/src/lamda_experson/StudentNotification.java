package lamda_experson;

import java.util.function.Consumer;

record Student(Integer id,String name,String course)
{
	
}
public class StudentNotification {

	public static void main(String[] args) {
		
		Consumer<Student> s1 = std -> IO.println("Hello "+std.name()+"! welcome to the "+std.course()+" course");
		int num =Integer.parseInt(IO.readln("Enter number of students:"));
		for(int i=1;i<num;i++)
		{
		IO.println("Enter details for Student "+i+":");	
		Integer id =Integer.parseInt(IO.readln("Enter ID:"));
		String name=IO.readln("Enter Name:");
		String course=IO.readln("Enter Course:");
		Student stu = new Student(id, name, course);
		s1.accept(stu);
		}

	}

}
