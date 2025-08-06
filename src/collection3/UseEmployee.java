package collection3;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseEmployee {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    String [] c=args[2].split(",");
 
    Employee c1=new Employee(a[0],Integer.parseInt(a[1]),Boolean.parseBoolean(a[2]));
    Employee c2=new Employee(b[0],Integer.parseInt(b[1]),Boolean.parseBoolean(b[2]));
    Employee c3=new Employee(c[0],Integer.parseInt(c[1]),Boolean.parseBoolean(c[2]));
    
    ArrayList<Employee>employees=new ArrayList<>();
    employees.add(c1);
    employees.add(c2);
    employees.add(c3);
    
    List<Employee>d=employees.stream().filter(e->e.getisMarried()).collect(Collectors.toList());
    d.forEach(e->System.out.println(e));
    

  }
}
class Employee {
  String name;
  int age;
  boolean isMarried;
  
  public void setname(String name) {
    this.name=name;
  }
  public String getname() {
    return name;
  }
  public void setage(int age) {
    this.age=age;
  }
  public int getage() {
    return age;
  }
  public void setisMarried(boolean isMarried) {
    this.isMarried=isMarried;
  }
  public boolean getisMarried() {
    return isMarried;
  }
   public Employee(String name,int age,boolean isMarried) {
    this.name=name;
    this.age=age;
    this.isMarried=isMarried;
  }
  public String toString() {
    return name+age+isMarried;
  }
}
    