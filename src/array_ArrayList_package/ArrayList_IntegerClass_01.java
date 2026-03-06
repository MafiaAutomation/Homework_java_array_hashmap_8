package array_ArrayList_package;

import java.util.ArrayList;

public class ArrayList_IntegerClass_01 {

	public static void main(String[] args) {
		// ArrayList_IntegerClass
		
		ArrayList<Integer>Numbers= new ArrayList<>();
        Numbers.add(10);
		Numbers.add(20);
		Numbers.add(30);
		Numbers.add(40);
		
		System.out.println("The numbers are:"+ Numbers);
		
		//remove option:
        //Numbers.remove(Integer.valueOf(30));
		//System.out.println("After removing 30:"+Numbers);
		
		//get option:
		//int num = Numbers.get(2);
		//System.out.println("Element at index 2:"+num);
		
		//size option:
		for(int i = 0; i<Numbers.size();i++) {
        	
		     System.out.println(Numbers);   
		        
			}
	}

}
