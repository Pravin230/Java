package oop3;

public class UseSon {

	public static void main(String[] args) {
		Son s=new Son("raja",70,"india",1645,true,50000f,"Caption");
		System.out.println(s);
		}
}
class GrandFather {
	private String name;
	 private int age;
	 private String nation;
	 public void setname(String name) {
		 this.name=name;
	 }
	 public void setage(int age) {
		 this.age=age;
	 }
	 public void setnation(String nation) {
		 this.nation=nation;
	 }
	 public String getname() {
		 return name;
	 }
	 public int getage() {
		 return age;
	 }
	 public String getnation() {
		 return nation;
	 }

public GrandFather (String name,int age,String nation) {
	this.name=name;
	this.age=age;
	this.nation=nation;
}
public String toString() {
	return name+" "+age+" "+nation;
}
}
class Father extends GrandFather {
	private int id;
	private boolean gender;

public void setid(int id) {
	this.id=id;
}
public void setgender(boolean gender) {
	this.gender=gender;
}
public int getid() {
	return id;
}
public boolean getgender() {
	return gender;
}
public Father(String name,int age,String nation,int id,boolean gender) {
	super(name,age,nation);
	this.id=id;
	this.gender=gender;
}
public String toString() {
	return super.toString()+" "+id+" "+gender;
}
}
class Son extends Father {
	private float salary;
	private String role;
	
	public void setsalary(float salary) {
		this.salary=salary;
	}
	public void setrole(String role) {
		this.role=role;
	}
	public float getsalary() {
		return salary;
	}
	public String role() {
		return role;
	}
	public Son(String name,int age,String nation,int id,boolean gender,float salary,String role) {
		super(name,age,nation,id,gender);
		this.salary=salary;
		this.role=role;
	}
	public String toString() {
		return super.toString()+" "+salary+" "+role;
	}
}