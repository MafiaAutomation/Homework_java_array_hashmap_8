package array_ArrayList_package;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_StringClass_02 {

	public static void main(String[] args) {
		// ArrayList StringClass

		ArrayList<String>name =
		new ArrayList<>(Arrays.asList("Karim","Rahim","Jabbor"));
		        
		System.out.println(name.get(0));
		System.out.println(name.get(1));
		System.out.println(name.get(2));
		        
		 for(int i = 0; i<name.size();i++) {
		        	
		     System.out.println(name);   
		        
			}
	}

}
