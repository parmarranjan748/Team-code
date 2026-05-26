package module3.ArrayProgram;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListProgram_Itreator {

	public static void main(String[] args) {
		
		ArrayList<String> a1= new ArrayList<String>();
		a1.add("1.ranjdn");
		a1.add("2.mohan");
		a1.add("3.monu");
		a1.add("4.sonu");
		System.out.println(a1);
		
		Iterator<String> i2 = a1.iterator();
		System.out.println("Iteration using iterator");
		while(i2.hasNext()) {
			System.out.println(i2.next());
		}
		

	}

}
