package object_oriented_inheritance;

public class Dog extends Animal {
	
	String breed="Jerman sheperd";
	
	public void bark() {
		System.out.println("Barking");
	}
	
	void display(){
		System.out.println("Animal height : "+super.height);
		System.out.println("Dog breed name: "+this.breed);
	}
	
}
