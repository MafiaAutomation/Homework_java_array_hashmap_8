package array_ArrayList_package;


import java.util.Arrays;
import java.util.Scanner;

public class Array_StringClass_03 {

	public static void main(String[] args) {
		// String Array extra
		String fruitscart[]= {"Mango-3", "Banana-3","Orange","Apple"};
		String friendsname[]= {"Lipi","Rumana","Suporna","Shumi"};
		
		System.out.println("My fruitscart");
		System.out.println(fruitscart[0]);
		System.out.println(fruitscart[1]);
		System.out.println("We are friends");
		System.out.println(friendsname[0]);

		System.out.println("All my favourite fruits " +":");
		for(int i = 0; i<fruitscart.length;i++) {
	    	 System.out.println(fruitscart[i]);
	    	 
	    	  
	}
		System.out.println("My serial number is:");
		String[]arr = {"One","Two","Three"};
   	    System.out.println(Arrays.toString(arr));
   	    System.out.println(arr[0]);
   	 
}
		
		}
