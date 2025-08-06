package collection3;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseFan {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    String [] c=args[2].split(",");
 
    Fan fan1=new Fan(a[0],Integer.parseInt(a[1]),Integer.parseInt(a[2]));
    Fan fan2=new Fan(b[0],Integer.parseInt(b[1]),Integer.parseInt(b[2]));
    Fan fan3=new Fan(c[0],Integer.parseInt(c[1]),Integer.parseInt(c[2]));
    
    ArrayList<Fan>fans=new ArrayList<>();
    fans.add(fan1);
    fans.add(fan2);
    fans.add(fan3);
    
    long d=fans.stream().filter(e->e.getdebtamount()>3).count();
    System.out.println(d);
    

  }
}
class Fan {
 private String name;
 private int age;
 private int debtamount;
  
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
  public void setdebtamount(int debtamount) {
    this.debtamount=debtamount;
  }
  public int getdebtamount() {
    return debtamount;
  }
   public Fan(String name,int age,int debtamount) {
    this.name=name;
    this.age=age;
    this.debtamount=debtamount;
  }
  public String toString() {
    return name+","+age+","+debtamount;
  }
}
    