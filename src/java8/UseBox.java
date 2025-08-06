package java8;

public class UseBox {
  public static void main(String [] args) {
    int length=Integer.parseInt(args[0]);
    int  breadth=Integer.parseInt(args[1]);
    int height=Integer.parseInt(args[2]);
    Box pen=(x,y,z)->x*y*z;
    System.out.println(pen.cube(length,breadth,height));
  }
}
@FunctionalInterface
interface Box {
  int cube(int length,int breadth,int height);
}
