package object_oriented_inheritance;

public class ALLMain {
	
	public static void main(String[] args) {
		
		CEO c=new CEO();
		
		c.emp_demo();
		
		c.manager_demo();
		
		c.ceo_demo();
		System.out.println();
		
		System.out.println("*********************Displaying Information ********************************");
		System.out.println();
		c.display();
	}

}
