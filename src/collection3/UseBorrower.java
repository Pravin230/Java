package collection3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UseBorrower {
  public static void main(String [] args) {
    String [] a=args[0].split(",");
    String [] b=args[1].split(",");
    String [] c=args[2].split(",");
 
    Borrower borrower1=new Borrower(a[0],Integer.parseInt(a[1]),Integer.parseInt(a[2]));
    Borrower borrower2=new Borrower(b[0],Integer.parseInt(b[1]),Integer.parseInt(b[2]));
    Borrower borrower3=new Borrower(c[0],Integer.parseInt(c[1]),Integer.parseInt(c[2]));
    
    ArrayList<Borrower>borrowers=new ArrayList<>();
    borrowers.add(borrower1);
    borrowers.add(borrower2);
    borrowers.add(borrower3);
    
    List<Borrower>d=borrowers.stream().filter(e->e.debtamount>1000000).collect(Collectors.toList());
    d.forEach(e->System.out.println(e));
    

  }
}
class Borrower {
  String name;
  int age;
  int debtamount;
  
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
   public Borrower(String name,int age,int debtamount) {
    this.name=name;
    this.age=age;
    this.debtamount=debtamount;
  }
  public String toString() {
    return name+","+age+","+debtamount;
  }
}
    