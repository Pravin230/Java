package java8;

public class UsePen {
  public static void main(String [] args) {
    int price=Integer.parseInt(args[0]);
    
    Pen pen=(p)->(float)p;
    System.out.println(pen.penPrice(price));
  }
}
@FunctionalInterface
interface Pen {
  float penPrice(int price);
}

