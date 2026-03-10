package object_oriented_inheritance;

public class Teacher {
	
	String name ="Nanjunda K M";
	
	public void display() {
		System.out.println("Techer name is : " +name);
		
	}
	
	Teacher(){
		System.out.println("Calling from constructor!!!!!");
		System.out.println("Teacher is teaching lessons ");
	}
	Teacher(int age ){
		System.out.println("Teacher is teaching lessons Nanjunda ");
		System.out.println("Age: "+age);
	}

}
