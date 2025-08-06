package java8;


public class UseHotel {
  public String nonVegFood(String foodStatus){
    return foodStatus;
  }
  public static void main(String [] args) {
    String foodStatus=args[0];
   UseHotel h=new UseHotel();
    Hotel l=h::nonVegFood;
 
    System.out.println(l.vegFood(foodStatus));
  }
}
interface Hotel {
  public String vegFood(String foodStatus);
}

