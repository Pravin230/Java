package collection.map;

import java.util.HashMap;

import java.util.Map;

public class hashtable {
	public static void main(String[] args) {
		HashMap<Integer, String> ex=new HashMap<Integer, String>();
		
		ex.put(1, "selva");
		ex.put(2,"pravin");
		ex.put(3, "senthil");
//		ex.put(null, "null");
		ex.put(5, "senthil");
		ex.put(null, "employee");
		
		System.out.println(ex);
		System.out.println(ex.containsKey(5));
	ex.putIfAbsent(6, "gokul");
	System.out.println(ex.keySet());
	System.out.println(ex.values());
	System.out.println(ex.entrySet());
	System.out.println();
		System.out.println(ex);
		// Pravin mass
		
		
		
		
	}

}
