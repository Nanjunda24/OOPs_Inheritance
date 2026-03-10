package object_oriented_inheritance;

public class Manager1 extends Developer{
	
	double allowance;
	
	Manager1(String name, double baseSalary,double bonous,double allowance){
		super(name, baseSalary,bonous);
		this.allowance = allowance;	
		
		
	}
	double calculateSalary() {
		return super.calculateSalary() + allowance;
	}

}
