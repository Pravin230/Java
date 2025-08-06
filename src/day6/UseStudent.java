package day6;

public class UseStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		s1.name="dhanush";
		s1.fees=34000;
		s1.age=19;
		s1.ismale=true;
		s1.intial='a';
		Student s2=new Student();
		s2.name="ajay";
		s2.fees=56000;
		s2.age=21;
		s2.ismale=true;
		s2.intial='H';
		Student s3=new Student();
		s3.name="rajesh";
		s3.fees=44000;
		s3.age=26;
		s3.ismale=true;
		s3.intial='G';

		Student s4=new Student();
		s4.name="kannan";
		s4.fees=54000;
		s4.age=36;
		s4.ismale=true;
		s4.intial='B';
		
		Student s5=new Student();
		s5.name="dhanushraja";
		s5.fees=47000;
		s5.age=29;
		s5.ismale=true;
		s5.intial='T';
		
		Student [] s= {s1,s2,s3,s4,s5};
		
		for(int i=0;i<s.length;i++) {
		if(s[i].name.length()%2==0){
			
			System.out.println(s[i].name);  
		System.out.println(s[i].name+" "+s[i].fees+" "+s[i].age+" "+s[i].ismale+" "+s[i].intial);
		}
		}
		int max=s[0].age;
		for(int i=0;i<s.length;i++) {
			if(max>s[i].age) {
				max=s[i].age;
				
			}
		}
			
		
		System.out.println(max);
		
		for(int i=0;i<s.length;i++) {
			if(s[i].fees>50000&&s[i].fees<100000){
				System.out.println(s[i].name);
				
			}
		}
   String max1=s[0].name;
   for(int i=0;i<s.length;i++) {
	   if(s[i].name.length()>max1.length()) {
		   max1=s[i].name;
		   
	   }
   }
		   System.out.println(max1);
		   
	   
   
   
		
	}

}
class Student {
		String name;
		int fees;
		int age;
		boolean ismale;
		char intial ;
		
}
