package Selenium;

public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		int a =6;
		String var = "Divya Agrawal";
		double b= 5.9;
		boolean c= true;
		System.out.println(a + " is the value stored in a");
		System.out.println(var);
		
		//Arrays -
		int[] arr1 = new int[5];
		arr1[0] = 4;
		arr1[1] = 5;
		arr1[2] = 6;
		arr1[3] = 7;
		arr1[4] = 10;
		
		int[] arr2 = {0,1,2,3,4};
		System.out.println(arr2[3]);
		
		// for loop
		for(int i=0 ; i <arr1.length; i++ ) {
			System.out.println(arr1[i]);
		}
	 // for loop string
		String[] name = {"divya", "agrawal", "school", "books"};
		for(int i =0 ; i < name.length ; i++) {
			System.out.println(name[i]);
		}
		
		// enhanced for loop
		for(String s : name) {
			System.out.println(s);
		}
		
		

	}

}
