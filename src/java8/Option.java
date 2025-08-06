package java8;

import java.util.Optional;

public class Option {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Optional<String>a=Optional.of("hi");
  System.out.println(a);
  Optional<String>b=Optional.of("hi");
  System.out.println(b);
  Optional<String>c=Optional.empty();
  System.out.println(c);
  if(c.isPresent()) {
	  System.out.println(c);
  } else {
	  System.out.println("value is empty");
  }
  String d=" ";
  Optional<String>f=Optional.ofNullable(d);
  System.out.println(f);
	}

}
