package com.peit;

public class Simple {

		
		int data(int a, int b) 
				{
					return a + b;
				}
		public int getsquare(int f)
				{
					return f*f;
				}
		int squareroot(int a )
				{
					return a*a;
				}
	

		public static void main(String[] args) {
			
				int a = 10;
				int b = 15;
				int f = 5;
			
			Simple obj = new Simple();
			
			System.out.println(obj.getsquare(f));
			System.out.println(obj.squareroot(a));
			
			int add = obj.data(a, b);
			System.out.println(add);
			
			
			
			
			
			
		}
		
}
