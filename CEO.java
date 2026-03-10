package object_oriented_inheritance;

public class CEO extends Manager {
	
	String name="Likhith";
	
	public void ceo_demo() {
		
		System.out.println("From CEO- Demo");
	}
	
	void display() {
		
		System.out.println("ID of the emoployee: "+super.emp_id);
		System.out.println("Name of the Employee: "+super.emp_name);
		System.out.println("Manager name: "+super.name);
		System.out.println("Name of the CEO: "+this.name);
	}

}
