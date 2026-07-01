package Selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

public class test1 {

	 
		//@Test
		public  void regular(){
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("Alia");
		names.add("Divya");
		names.add("Anshika");
		names.add("Viraaj");
		names.add("Akhil");
		
		int count=0;
		for(int i=0;i<names.size();i++) {
			String actual = names.get(i);
			if(actual.startsWith("A")) {
				count++;
			}
		}
		
     System.out.println(count);
    
		}	
		
		//@Test
		public  void streamfilter() {
			ArrayList<String> names = new ArrayList<String>();
			names.add("Alia");
			names.add("Divya");
			names.add("Anshika");
			names.add("Viraaj");
			names.add("Akhil");
			
			Long c=names.stream().filter(s ->s.startsWith("A")).count();
			 System.out.println(c);
		}
	
	

    @Test
    public void unique() {
    	List<Integer> values= Arrays.asList(3,2,2,5,7,9,7);
    	//values.stream().distinct().forEach(s->System.out.println(s));
    	values.stream().distinct().sorted().forEach(s->System.out.println(s));
    }
}

