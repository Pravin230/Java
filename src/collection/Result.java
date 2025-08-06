package collection;

import java.util.ArrayList;

public class Result {
  public static void main(String [] args) {
    String [] v=args[0].split(",");
  char a=v[0].charAt(0);
  char b=v[1].charAt(0);
  char c=v[2].charAt(0);
   char d=v[3].charAt(0); 
    
    
    ArrayList<Character>letters=new ArrayList<>();
    letters.add(a);
    letters.add(b);
    letters.add(c);
    letters.add(d);
    for(int i=0;i<letters.size();i++) {
      System.out.println(letters.get(i));
    }
  }
}

