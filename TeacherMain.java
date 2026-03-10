package object_oriented_inheritance;

public class TeacherMain {
	public static void main(String[] args) {
		
		StudentTeacher s =  new StudentTeacher();
		System.out.println("-----------------------------");
		
		s.display();
		
		System.out.println("-------------------------------");
		System.out.println("Name: "+s.name);
		System.out.println("--------------------------------");
		s.display2();
		
	}

}
