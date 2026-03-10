package object_oriented_inheritance;

public class Parent2 extends GrandParent{
	
	String father = super.name;
	String mother = super.wife;
	String wifeM = "Indramma";
	int age =40;
	void displayParentDetails() {
		System.out.println("Father: "+father);
		System.out.println("Mother : "+mother);
		System.out.println("Wife: "+wifeM);
		System.out.println("Age: "+age);
	}

}
