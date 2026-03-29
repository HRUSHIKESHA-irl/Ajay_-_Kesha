package com.data;

import com.peit.*;



import com.peit.Simple; // I am importing Simple class using import option



public class Concepts extends Test // Extend 
			{

	public static void main(String[] args) {
		
		int a = 20;
		int b = 63;
		
		Simple file = new Simple(); // i am calling object to  class  Simple
		
		//Docfile obj = new Docfile(); 
		
		
		
		//Parent class is Test
		// Child Class is Concepts # Condition: [we create Object for child class Concepts not for Parent test]
		// Benifits of using OUTSIDE PACKAGE BY SUB CLASS ONLY (it has characters of parent and child)
		
		Concepts fresh = new Concepts();
		
		fresh.display();
		System.out.println(file.getsquare(a)); // (public -- Outside package)
		
		System.out.println(fresh.mult(a, a, b)); // (public ==	OUTSIDE PACKAGE BY SUBCLASS ONLY)
		System.out.println(fresh.gamma(a, b)); // (Protected == OUTSIDE PACKAGE BY SUBCLASS ONLY)
		
		// System.out.println(obj.name); (Default is not access to outside package)
		
		
		
		

	}

}
