package object_oriented_inheritance;

public class Vehicle1Driver {
	
	public static void main(String[] args) {
		
		Electric e=new Electric();
		
		e.move();
		//e.fuel();  //we can't access
		e.charge();
		System.out.println("___________________________________");
		
		Car1 c=new Car1();
		
		c.move();
		c.fuel();
	
	}

}
