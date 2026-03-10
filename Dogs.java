package object_oriented_inheritance;

public class Dogs extends Animals {
	
	boolean isSuper ;
	
	public Dogs(String name,int age ,int leg, int price,boolean isBeautiful) {
		super(name, age, leg, price);
		this.isSuper = isBeautiful;
	}
	@Override
	void display() {
		System.out.println("Dog making sound!!!");
		System.out.println("Name of the animal: "+name);
		System.out.println("Age of the animal: "+age);
		System.out.println("Legs of the animal: "+leg);
		System.out.println("Price of the animal: "+price);
		System.out.println("The dog is beautifull or not: "+isSuper);
	}

}
