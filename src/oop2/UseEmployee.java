package oop2;
class Employee {
	String name;
	int age;
	float height;
	
} class engineer extends Employee {
	String role;
	float experience;
	
} class softwareengineer extends engineer {
 float salary;
 
}
public class UseEmployee {

	public static void main(String[] args) {
	softwareengineer s=new softwareengineer ();
	s.name="akash";
	s.age=28;
	s.height=5.6F;
	s.role="analyst";
	s.salary=35000F;
	
	System.out.println(s.name+" "+s.age+" "+s.role+" "+s.salary);

	}

}
