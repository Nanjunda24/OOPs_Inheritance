package object_oriented_inheritance;

public class Student extends Person{
	
		public void display()
		{
			System.out.println(name);
			System.out.println(age);
			study();
			System.out.println(address);
			
		}
		public static void main(String[] args) {
			System.out.println(address);
			Student s1=new Student();
			s1.display();
			
		}

	}
	


