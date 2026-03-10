package object_oriented_inheritance;

public class Student1 extends Parent1{
	
	int id;
	 Student1()
	 {
		 
	 }
	 Student1(int id){
		 super();
		 this.id=id;
		 System.out.println("ID: "+id);
	 }
}
