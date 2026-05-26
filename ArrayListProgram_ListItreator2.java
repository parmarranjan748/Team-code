package module3.ArrayProgram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListProgram_ListItreator2 {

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
		
		ListIterator<String> i3= a1.listIterator();
		System.out.println("Forward iternation using iterator");
		while(i3.hasNext()) {
			System.out.println(i3.next());
		}
		
		ListIterator<String> i4= a1.listIterator();
		System.out.println("Backward iternation using iterator");
		while(i3.hasPrevious()) {
			System.out.println(i3.previous());
		}
		

	}

}
