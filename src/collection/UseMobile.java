package collection;

import java.util.ArrayList;

class Mobile {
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
	public Mobile(String brand, char ask, int price, Boolean iswaterProof) {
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

public class UseMobile {

	public static void main(String[] args) {
		Mobile m1=new Mobile("sung",'A',23456,false);
		Mobile m2=new Mobile("sam",'H',4500,true);
		Mobile m3=new Mobile("nokia",'L',5600,false);
		Mobile m4=new Mobile("oneplus",'N',7900,true);
		Mobile m5=new Mobile("mode",'K',4500,true);
		ArrayList<Mobile>shop=new ArrayList<>();
		shop.add(m1);
		shop.add(m2);
		shop.add(m3);
		shop.add(m4);
		shop.add(m5);
		System.out.println(shop);
		
		int max=shop.size();
		for(int i=0;i<shop.size();i++) {
			if(max<shop.get(i).price) {
               max=shop.get(i).price;
			}
		}
			System.out.println(max);

		int	max1=shop.size(); 
			for(Mobile x:shop) {
				if(max1<x.price) {
					max1=x.price;
				}
}     System.out.println(max1);
   
for(int i=0;i<shop.size();i++) {
	if(shop.get(i).brand.length()%2==1) {
		System.out.print(shop.get(i).brand);
		
	}
}
  shop.forEach(x-> {
	if(x.brand.length()%2==0) { System.out.println(x.brand);}
} );                                                                                                                                                                                        
	
//for(int i=0;i<shop.size();i++) {
	//System.out.println(charAt(shop.brand.length()-1);
//}
for(Mobile x:shop) {
	System.out.println(x.brand.charAt(x.brand.length()-1));
}
shop.forEach(x-> {
	System.out.println(x.brand.charAt(x.brand.length()-1));
	});

shop.forEach(x-> {
	if(x.IswaterProof==true) {System.out.println(x.price+x.price*5/100);}
});
for(Mobile x:shop) {
	if(x.IswaterProof==true) {
		System.out.println(x.price+x.price*5/100);
	}
}
}
}
