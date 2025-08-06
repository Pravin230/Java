package collection;

import java.util.ArrayList;

public class All {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 ArrayList <Integer>nums=new ArrayList<>();
 nums.add(14);
 nums.add(16);
 nums.add(18);
 nums.add(45);
 nums.add(21);
 nums.add(10);
 
 System.out.println(nums);
 System.out.println(nums.get(0));
 System.out.println(nums.size());
 nums.set(0,11);
 System.out.println(nums);
 nums.remove(1);
 System.out.println(nums);
 for(int i=0;i<nums.size();i++) {
	 System.out.println(nums.get(i));
 }
 for(Integer x:nums) {
	 System.out.println(x);
	 
 }
 for(int i=0;i<nums.size();i++) {

	 if(nums.get(i)%2==0) {
		 System.out.print(nums.get(i)+" ");
		 System.out.println("fghj");
	 }
 }
 int max1=nums.size();
 for(Integer x:nums) {
	 if(max1<x) {
		 max1=x;
	 }
 }
	 System.out.println(max1);
 int max=nums.size();
	 for(int i=0;i<nums.size();i++) {
		 if(max<nums.get(i)) {
			 max=nums.get(i);
		 }
	 }
	 System.out.println(max);
	 
	 
	 nums.forEach(x-> {
		if(x%2==0){System.out.println(x);}
		});
}
}
