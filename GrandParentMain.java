package object_oriented_inheritance;

public class GrandParentMain {
	
	public static void main(String[] args) {
		
	
//	create an object for last child , so all calsses will be present in last child class itself.
	
	Child2 c = new Child2();
	System.out.println("---------------Grand Parent---------------");
	c.dispalyGrandParent();
	GrandParent g = new  GrandParent();
	
	g.name= "Nanjunda Gowda K";
	
	
	g.dispalyGrandParent(); //only g object properties is changed
	c.dispalyGrandParent();
	
	System.out.println("---------------Parent----------------------");
	c.displayParentDetails();
	System.out.println("----------------Child----------------------");
	c.displayChild();
	
	
	
	


	}
	}
