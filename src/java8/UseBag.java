package java8;


public class UseBag {
  public static void main(String [] args) {
    int bagPrice=Integer.parseInt(args[0]);
    
    Bag pen=(p)->(float)p;
    System.out.println(pen.laptopWeight(bagPrice));
  }
}
@FunctionalInterface
interface Bag {
  float laptopWeight(int bagPrice);
}

