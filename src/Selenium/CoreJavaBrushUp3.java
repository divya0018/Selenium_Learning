package Selenium;

public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		//String is an object that represents the sequence of characters.
        String S= "school"; // this is literal in string
        
        String s1 = new String("Divya Agrawal is QA"); // This is object using String
        String[] splittedString = s1.split(" ");
        System.out.println(splittedString[0]);
        System.out.println(splittedString[1]);
        System.out.println(splittedString[2]);
        System.out.println(splittedString[3]);
        for(int i=s1.length()-1;i>=0;i--) {
        	System.out.print(s1.charAt(i));
        }
	}

}
