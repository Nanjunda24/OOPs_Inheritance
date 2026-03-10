package object_oriented_inheritance;

public class StudentTeacher extends Teacher {
	
	String name2 = "Charan H G ";
	int age2 = 21 ;
	
	void display2() {
		System.out.println("Student name : "+super.name);
		System.out.println("Student age : "+age2);
		System.out.println("Student listening class!!!!!");
	}
	StudentTeacher(){
		super(35);
		System.out.println("Constrcutor form student class ");
		
	}

}
