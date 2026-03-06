package array_ArrayList_package;

public class Array_StringClass_01 {

	public static void main(String[] args) {
		// String array
		
		String [] values = {"This ", "is ", "array ","of ", "strings:"};
		System.out.println(values[0]);
		System.out.println(values[1]);
	    System.out.println(values[2]);
	    System.out.println(values[3]);
	    System.out.println(values[4]);
	    
		System.out.println(values[0]+" "+values[1]+" "+values[2]+" "+values[3]+ " "+values[4]);
	    
		
	    for(int i = 0; i<values.length;i++) {
        	
	       	 System.out.print(values[i]);  
	       	
	       	 
	}
	    
	    System.out.println('\n'+"Length of the array is:");
	    System.out.println(values.length);
}
}