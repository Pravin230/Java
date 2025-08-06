package oop1;
public class UseAc {
	public static void main(String [] args) {
		compressor c=new compressor();
		c.setbrand("neo");
		c.setcapacity(1200);
		
		Ac a=new Ac();
		a.setcolor("blue");
		a.setprice(12000);
		a.setcompressor(c);
		System.out.println(a.getcolor()+" "+a.getprice()+" "+a.getcompressor().getbrand()+" "+a.getcompressor().getcapacity());
		
	}
}
class compressor {
	private String brand;
	private int capacity;
	public void setbrand(String brand) {
		this.brand=brand;
	}
	public void setcapacity(int c) {
		capacity =c;
	}
	public String getbrand() {
		return brand; 
	}
	public int getcapacity() {
		return capacity;
	}
}
    class Ac {
	private String color;
	private int price;
	private compressor compressor;
	public void setcolor(String color) {
		this.color=color;
	}
		public void setprice(int price) {
			this.price=price;	
		}
		public void setcompressor(compressor c) {
			compressor =c;
	}
	public String getcolor() {
		return color;
	}
	public int getprice() {
		return price;
	}
	public compressor getcompressor() {
		return compressor;
	}
	
    }

