package oop2;
class Huma {
	String name;
	int age;
	float height;
	Boolean gender;
	
}
class Teacher extends UseHuman1 {
	String role;
	float experience;
	float salary;
	
}



public class UseHuma {

	public static void main(String[] args) {
	Teacher t=new Teacher () ;
	t.name="akash";
	t.age=24;
	t.height=6.2f;
	t.gender=true;
	t.experience=1.5f;
	t.salary=25000f;
	
	
	System.out.println(t.name+" "+t.age);
	}
}
