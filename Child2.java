package object_oriented_inheritance;

public class Child2 extends Parent2 {
	
	
	
	String name = "Nanjunda K M";
	String father = "Muddankegowda K C";
	String mother = super.wifeM;
	int age = 21 ;
	
	void displayChild() {
		System.out.println("Name: "+name);
		System.out.println("Father: "+father);
		System.out.println("MMother: "+mother);
		System.out.println("Age: "+age);
		
	}
	
	

}
