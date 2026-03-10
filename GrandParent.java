package object_oriented_inheritance;

public class GrandParent {
//	multilevel inheritance: One classes inherits properties and behavior from the another class ,
//	which class inherits properties and methods from another class o(it's like chailn)
	
	String name="Chenne Gowda K N";
	String wife = "Boramma";
	int age = 21;
	
	void dispalyGrandParent() {
		System.out.println("Name: "+name);
		System.out.println("Wife: "+wife);
		System.out.println("Age: "+age);
	}
}
	
	