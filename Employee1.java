package object_oriented_inheritance;

public class Employee1 {
	String name;
	double baseSalary;
	
	
	Employee1(String name, double baseSalary){
		this.name  = name;
		this.baseSalary = baseSalary;
	}
	
	double calculateSalary() {
		return baseSalary;
	}
}