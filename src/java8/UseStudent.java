package java8;


public class UseStudent {
  public static void main(String [] args) {
    int sSc=Integer.parseInt(args[0]);
    int    hSc   =Integer.parseInt(args[1]);
    int      degree =Integer.parseInt(args[2]);
    Student pen=(x,y,z)->x+y+z;
    System.out.println(pen.marks(sSc,hSc,degree));
  }
}
@FunctionalInterface
interface Student {
  int marks(int sSc,int hSc,int degree);
}

