package module3.ArrayProgram;

import java.util.ArrayList;

public class ArrayListProgram_remove {

	public static void main(String[] args) {
		
		ArrayList<String> a1= new ArrayList<String>();
		a1.add("ranjdn");
		a1.add("mohan");
		a1.add("monu");
		a1.add("sonu");
		System.out.println(a1);
		
		ArrayList<String> a2= new ArrayList<String>();
		a2.add("kush");
		a2.add("rahul");
		a2.add("sobhit");
		a2.add("mohit");
		System.out.println(a2);
		
		a1.addAll(a2);
		System.out.println(a1);
		
		/*a1.remove("monu");
		System.out.println(a1);
		
		a1.remove(2);
		System.out.println(a1);*/
		
		a1.removeAll(a2);
		System.out.println(a1);

	}

}
