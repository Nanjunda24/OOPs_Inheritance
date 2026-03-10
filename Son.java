package object_oriented_inheritance;

public class Son extends Father {
	
	String name="Nanjunda K M";
	
	void sonData() {
		System.out.println("Father : "+super.name); 
		System.out.println("Son : " +this.name);
		
		//System.out.println("Son :" +name);
	}

}
