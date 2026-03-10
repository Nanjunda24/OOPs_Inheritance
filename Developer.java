package object_oriented_inheritance;

public class Developer extends Employee1 {
	
	double bonous;
	
	Developer(String name,double baseSalary,double bonous){
		super(name,baseSalary);
		this.bonous = bonous;
	}
	
	double calculateSalary(){
		return baseSalary + bonous;
	}

}
