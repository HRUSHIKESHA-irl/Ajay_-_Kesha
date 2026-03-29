package com.peit;

public class Operators {

	public static void main(String[] args) {
		int x = 10;
		System.out.println(x++);
		System.out.println(++x);
			//	 (x++)  x =10 ++ 1  
			//  (++x) ++1 + x = 11 12
		System.out.println(x--); // x-- 12
		System.out.println(--x); // --x 10
		
		int a = 10;
		int b = -30;
		boolean c = true;
		boolean d = false;
		
		System.out.println(~a);  //	n = -(n+1) -(10+1)
		System.out.println(~b);	 //	n = -(n+1)  -(-30+1)
		
		System.out.println(!c);
		System.out.println(!d);
		
	}

}
