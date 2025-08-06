package collection3;

import java.util.*;
import java.util.stream.Collectors;

class Same {
	String brand;
	char ask;
	int price;
	Boolean IswaterProof;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public char getAsk() {
		return ask;
	}
	public void setAsk(char ask) {
		this.ask = ask;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Boolean getIswaterProof() {
		return IswaterProof;
	}
	public void setIswaterProof(Boolean iswaterProof) {
		IswaterProof = iswaterProof;
	}
	public Same(String brand, char ask, int price, Boolean iswaterProof) {
		super();
		this.brand = brand;
		this.ask = ask;
		this.price = price;
		IswaterProof = iswaterProof;
	}
	@Override
	public String toString() {
		return "mobile [brand=" + brand + ", ask=" + ask + ", price=" + price + ", IswaterProof=" + IswaterProof + "]";
	}
	}
public class UseSame {
     public static void main(String[] args) {
		Same m1=new Same("sung",'A',23456,false);
		Same m2=new Same("sam",'H',4200,true);
		Same m3=new Same("nokia",'L',5600,false);
	    Same m4=new Same("oneplus",'N',7900,true);
		Same m5=new Same("apple",'K',4500,true);
		
		ArrayList<Same>shop=new ArrayList<>();
		
		shop.add(m1);
		shop.add(m2);
		shop.add(m3);
		shop.add(m4);
		shop.add(m5);
		List<Same>a=shop.stream().filter(x->x.getBrand().equals("sam")).collect(Collectors.toList());
		System.out.println(a);
		
		List<String>b=shop.stream().map(x->x.getBrand()).collect(Collectors.toList());
		System.out.println(b);
		
		List<Integer>c=shop.stream().map(x->x.getPrice()).collect(Collectors.toList());
		System.out.println(c);
		
		List<Character>d=shop.stream().map(x->x.getAsk()).collect(Collectors.toList());
		System.out.println(d);
		
		List<String>e=shop.stream().map(x->x.getBrand()).filter(x->x.length()<5).collect(Collectors.toList());
		System.out.println(e);
		
		List<Integer>f=shop.stream().map(x->x.getPrice()).filter(X->X<5000).collect(Collectors.toList());
		System.out.println(f);
		
		List<String>g=shop.stream().map(x->x.getBrand()).filter(x->x.contains("o")).collect(Collectors.toList());
		System.out.println(g);
		
		List<String>h=shop.stream().filter(x->x.getIswaterProof()==false).map(x->x.getBrand()).collect(Collectors.toList());
		System.out.println(h);
		
		List<String>i=shop.stream().map(x->x.getBrand()).distinct().collect(Collectors.toList());
		System.out.println(i);
		
		long j=shop.stream().map(x->x.getBrand()).count();
		System.out.println(j);
		
		List<String>k=shop.stream().map(x->x.getBrand()).sorted().collect(Collectors.toList());
		System.out.println(k);
		
		int maxprice=shop.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
		System.out.println(maxprice);
		
		int min=shop.stream().map(x->x.getPrice()).min(Comparable::compareTo).get();
		System.out.println(min);
		
		Same maxobj=shop.stream().max(Comparator.comparing(Same::getBrand)).get(); 
		System.out.println(maxobj);
		
		Same minobj=shop.stream().min(Comparator.comparing(Same::getPrice)).get();
		System.out.println(minobj);
		
		List<String>ascen=shop.stream().map(x->x.getBrand()).sorted().collect(Collectors.toList());
		System.out.println(ascen);
		
		List<String>descen=shop.stream().map(x->x.getBrand()).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	    System.out.println(descen);	
	    
	    List<Same>ascob=shop.stream().sorted(Comparator.comparing(Same::getPrice)).collect(Collectors.toList());
	    System.out.println(ascob);
	    
	    List<Same>desob=shop.stream().sorted(Comparator.comparing(Same::getPrice).reversed()).collect(Collectors.toList());
	    System.out.println(desob);
	    
	    List<Same>limit=shop.stream().limit(1).collect(Collectors.toList());
	    System.out.println(limit);
	    
	    List<Same>skip=shop.stream().skip(3).collect(Collectors.toList());
	    System.out.println(skip);
	    
	    Same find=shop.stream().findFirst().get();
	    System.out.println(find);
	    
	    int secmax=shop.stream().map(x->x.getPrice()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	    System.out.println(secmax);
	    
	    Same thirobj=shop.stream().sorted(Comparator.comparing(Same::getPrice).reversed()).skip(2).findFirst().get();
	    System.out.println(thirobj);
	    
	    boolean anymatch=shop.stream().anyMatch(x->x.getBrand().equals("sam"));
	    System.out.println(anymatch);
	 
		// setprice
		Set<Integer> z = shop.stream().map(x -> x.getPrice()).collect(Collectors.toSet());
		System.out.println(z);
		// setObject
		Set<Same> a1 = shop.stream().collect(Collectors.toSet());
		System.out.println(a1);
		// mapObject
		Map<Integer, Same> b1 = shop.stream().collect(Collectors.toMap(x -> x.getPrice(), y1 -> y1));
		System.out.println(b1);
		Map<Integer,Same> l1=shop.stream().collect(Collectors.toMap(x->x.getPrice(),y2 -> y2));
		System.out.println(l1);
		// summing Integer
		int c1 = shop.stream().collect(Collectors.summingInt(x -> x.getPrice()));
		System.out.println(c1);
		// grouping by
		Map<String, Long> d1 = shop.stream().collect(Collectors.groupingBy(x -> x.getBrand(), Collectors.counting()));
		System.out.println(d1);
		Map<Integer, Long> e1 = shop.stream().collect(Collectors.groupingBy(x -> x.getPrice(), Collectors.counting()));
		System.out.println(e1);
		// setvalues
		List<Same> f1 = shop.stream().map(x -> {
						if (x.IswaterProof == true) {
				x.setPrice(x.getPrice() + x.getPrice() * 10 / 100);
			}
			return x;
		}).collect(Collectors.toList());
		System.out.println(f1);
		List<Same> g1 = shop.stream().map(x -> {
			if (x.getBrand().startsWith("i")) {
				x.setPrice(x.getPrice() + x.getPrice() * 10 / 100);
			}
			return x;
		}).collect(Collectors.toList());
		System.out.println(g1);
		List<Same> g17 = shop.stream().filter(x -> x.getBrand().equals("iphone")).peek(x->x.setPrice(x.getPrice() + x.getPrice() * 10 / 100))
		.collect(Collectors.toList());
		System.out.println(g17);


		// flatMap
		List<Integer> h1 = Arrays.asList(10, 20, 30, 40);
		List<Integer> i1 = Arrays.asList(50, 60, 70, 80);
		List<List<Integer>> j1 = Arrays.asList(h1, i1);
		System.out.println(j1);
		List<Integer> k1 = j1.stream().flatMap(x -> x.stream()).collect(Collectors.toList());
		System.out.println(k1);
		//sorted
		
		
	}

	  }
