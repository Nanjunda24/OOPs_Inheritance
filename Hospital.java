package object_oriented_inheritance;

public class Hospital {
	public static void main(String[] args) {
		
		Cardiologist c=new Cardiologist();
		
		c.name="Najunda K M";
		c.dlno=1234567;
		
		System.out.println(c.name);
		System.out.println(c.dlno);
		
		c.checkBP();
		c.checkPulse();
		c.bypassSurgery();
		
	}

}
