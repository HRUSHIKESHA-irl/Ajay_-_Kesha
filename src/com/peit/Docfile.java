package com.peit;

import com.peit.*;

public class Docfile {
	
		public void view() 
		{
			System.out.println("view todays match score");
		}
		private int age = 25;
		
		String name = "Hrushikesha";
		
		protected int sum() 
		{
			return age;
		}
		

	public static void main(String[] args) {
		
			Test data = new Test();
		
			Docfile obj = new Docfile();
			obj.view(); 
			System.out.println(obj.age); // (private == only can accesed by within Class only)
			System.out.println(obj.sum()); // (Protected == can accesed by within Class )
			System.out.println(obj.name); // (Default ----> within Class)
			System.out.println(data.gamma(0, 0)); // (Protected within package)

	}

}
