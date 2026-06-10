package Selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8,10};
		// if and else loop
		for(int i=0; i<arr.length; i++) {
			if(arr[i] % 2==0) {
				System.out.println(arr[i]);
			}
			else {
				System.out.println(arr[i]+ " is not multiple of 2");
			}
		}
		
		//Arraylist or Dynamic array
		ArrayList<String> a = new ArrayList<String>();
		// create an object of the class = obj.method
		a.add("company");
		a.add("snapmint");
		a.add("QA");
		a.add("selenium");
		System.out.println(a.get(2));
		 // for normal array we use length and for ArrayList we use size---> for the length of the array
		for(int i=0; i<a.size(); i++) {
			System.out.println(a.get(i));
		}
		System.out.println("*******************");
		//enchanced for loop
		for(String val : a) {
			System.out.println(val);
		}
		// item present is ArrayList
		System.out.println(a.contains("snapmint"));
		
		// convert normal array into arraylist by using asList and return type is List
		String[] name = {"divya", "agrawal", "school", "books"};
		List<String> nameArrays = Arrays.asList(name);
		nameArrays.contains("school");

	}

}
// break is the keyword which is used to exit from the for loop.