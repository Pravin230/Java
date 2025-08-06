package exception;

public class Callstack {
		public String getname() {
			System.out.println("hello world");
			getname();
			return "hi";
		}
		public static void main(String [] args) {
		Callstack c=new Callstack();
		System.out.println(c.getname());
	}
}
