package module3.ArrayProgram;

import java.util.ArrayList;

public class ArrayListProgram2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		//ArrayList<Double> a1 = new ArrayList<Integer>(); 
		a1.add(1555);
		a1.add(2563);
		a1.add(2365);
		System.out.println(a1);
		
		
		//a1.clear();
		//System.out.println(a1);
		boolean b1 = a1.isEmpty();
		System.out.println(b1);
		
		int i = a1.get(2);
		System.out.println(i);
		System.out.println(a1.size());
		int index = a1.indexOf(2563);
		System.out.println(index);

	}

}
