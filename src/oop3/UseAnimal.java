package oop3;//Abstract class method
abstract class Animal {
	abstract void makesound();
		public void eat() {
		System.out.print("Dog food");
	}
}
	class Dog extends Animal {
		public void makesound() {   
			System.out.println("LOL");
		}
	}
	public class UseAnimal {
    public static void main(String [] args) {
     Dog d=new Dog();
     d.eat();
     d.makesound();
	}
}
	
		                        
