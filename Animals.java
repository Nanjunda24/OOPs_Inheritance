package object_oriented_inheritance;

public class Animals {
	
	
	String name;
	int age ;
	int leg;
	double price ;
	
	public Animals(String name,int age , int leg, int price) {
		this.name = name;
		this.age = age ;
		this.leg = leg ;
		this.price = price ;
	}
	
	void display() {
		System.out.println("Animal making sound");
		System.out.println("Name of the animal: "+name);
		System.out.println("Age of the animal: "+age);
		System.out.println("Legs of the animal: "+leg);
		System.out.println("Price of the animal: "+price);
	}

}
