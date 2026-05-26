package module3.ArrayProgram;

import java.util.ArrayList;

public class ArrayListProgram_addall {

	public static void main(String[] args) {
		
		//ArrayList<Integer> a1 = new ArrayList<Integer>();
		ArrayList<Double> a1 = new ArrayList<Double>(); 
		a1.add(15.55);
		a1.add(256.3);
		a1.add(2.365);
		a1.add(24.36);
		a1.add(2,6.25);
		System.out.println(a1);
		ArrayList<Double> a2 = new ArrayList<Double>(); 
		a2.add(2.45);
		a2.add(8.36);
		a2.add(7.28);
		a2.add(9.25);
		System.out.println(a2);
		
		//a1.addAll(a2);// adding 2 collections
		a1.addAll(3, a2);
		System.out.println(a1);
		
		boolean b1 = a1.equals(a2);
		System.out.println(b1);

	}

}
