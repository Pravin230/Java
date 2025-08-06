package collection2;

import java.util.HashMap;
public class UseEmployee {
	  public static void main(String [] args) {
	    String [] a=args[0].split(",");
	    String [] b=args[1].split(",");
	    String [] c=args[2].split(",");
	    String [] d=args[3].split(",");
	    int f=Integer.parseInt(d[0]);
	    int g=Integer.parseInt(d[1]);
	    int h=Integer.parseInt(d[2]);
	    
	    
	    Employee p1=new Employee(a[0],Integer.parseInt(b[0]),c[0]); 
	    Employee p2=new Employee(a[1],Integer.parseInt(b[1]),c[1]);
	    Employee p3=new Employee(a[2],Integer.parseInt(b[2]),c[2]);
	    
	    HashMap <Integer,Employee> empDetail=new HashMap<>();
	    
	    empDetail.put(f,p1);
	    empDetail.put(g,p2);
	    empDetail.put(h,p3);
	    
	    for(Employee x:empDetail.values()) {
	      System.out.println(x+"="+empDetail.get(x));
	    }
	  }
	}
	class Employee {
	  String name;
	  int salary;
	  String company;
	  public void setname(String name) {
	    this.name=name;
	  }
	  public String getname() {
	    return name;
	  }
	  
	public void setsalary(int salary) {
	  this.salary=salary;
	}
	  public int getsalary() {
	    return salary;
	  }
	  public void setmodel(String company) {
	    this.company=company;
	  }
	  public String getcompany() {
	    return company;
	  }
	  public Employee(String name,int salary,String company) {
	    this.name=name;
	    this.salary=salary;
	    this.company=company;
	  }
	  public String toString() {
	    return name+" "+salary+" "+company;
	  }
	}
	  

