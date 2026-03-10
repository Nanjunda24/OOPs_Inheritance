package object_oriented_inheritance;

public class ChildDivya extends Parent3 {
	
	String name ="Divya";
	

	void DisplayDetais() {
		System.out.println("Father Name: "+super.name);  //super key word used to acces parent properties.
		System.out.println("Job: "+job);    //we can parent properties without super keyword only when variable name differemt from child and parent variable
		System.out.println("Age: "+age);
		System.out.println("Income: "+income);
	}
	
}
