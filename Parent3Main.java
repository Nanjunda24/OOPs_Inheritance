package object_oriented_inheritance;

public class Parent3Main {
	public static void main(String[] args) {
		
		ChildDivya d = new ChildDivya();
		System.out.println("-----------Divya-----------------");
		d.DisplayDetais();
		
		ChildSathisha s = new  ChildSathisha();
		System.out.println("-----------------------Sathisa K M---------------");
		s.DisplayDetais();
		
		
		ChildNanjunnda n = new ChildNanjunnda();
		System.out.println("--------------------Nanjunda------------------");
		n.DisplayDetais();
		
		System.out.println("Name: " +n.name);
		n.DisplayDetais();
		
	}

}
