package object_oriented_inheritance;

public class AnimalsMain {
	
	public static void main(String[] args) {
		
		Dogs d =new Dogs("Kulla",21,2,1200,true);
		
		d.display();
		System.out.println("=====================================================");
		d.display();
		
		System.out.println("====================");
		
		Dogs c = new Dogs("Lion",10,4,12000,false);
		
		c.display();
	}

}
