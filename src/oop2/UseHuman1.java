package oop2;
class Human1{
	private String name;
	private int age;
public Human1(String name,int age) {
	this.name=name;
	this.age=age;
}
public String toString () {
	return name+""+age;
}
}
class Teacher extends Human1 {
	private int salary;
	private float experience;
	
	public Teacher(String name,int age,int salary,float experience) {
		super(name,age);
		this.salary=salary;
		this.experience=experience;
	} public String toString() {
		return super.toString()+salary+experience;
		
	}
}
public class UseHuman1 {

	public static void main(String[] args) {
		Teacher t=new Teacher("akash",22,45000,1.5f);
	 System.out.println(t);
	}
}
