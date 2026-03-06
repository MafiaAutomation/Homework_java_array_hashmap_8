package array_ArrayList_package;

import java.util.ArrayList;

public class ArrayList_Get_Set_Remove_01 {

	public static void main(String[] args) {
		// ArrayList_Get_Set_Remove

		ArrayList<String> Names = new ArrayList<>();
		
		//Adding
		Names.add("Anis");
		Names.add("Adiba");
		Names.add("Abbas");
		
		//*Remove option:
		 //Names.remove(1);
		
		//*Get option:
		//String name= Names.get(0);
		
		//*Set/replace option:
		Names.set(1,"Daniel");
		
		System.out.println(Names);
				
	}

}
