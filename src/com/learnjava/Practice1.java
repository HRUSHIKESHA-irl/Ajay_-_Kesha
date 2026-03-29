package com.learnjava;

	class Data 
	{
		public int add(int a, int b)
			{
				return a + b;
			}
		public int sub(int a, int b)
			{
				return a - b;
			}
		public int mul(int a, int b)
			{
				return a * b;
			}
		public int div(int a, int b)
			{
				return a / b;
			}
		public float div(int a, float c)
			{
				return  a / c;
			}
		//public void find()
		{
			//void find();
		}
	}
		

public class Practice1 {

	public static void main(String[] args) {
		
		int  a = 25;
		int b = 15;
		float c = 4.65f;
		
		Data obj = new Data();
		
		int result = obj.add(a, b);
		System.out.println(result);
		
		int suboutput = obj.sub(a, b);
		System.out.println(suboutput);
		
		int multiply = obj.mul(a, b);
		System.out.println(multiply);
		
		int divide = obj.div(a, b);
		System.out.println(divide);
		
		float resdiv = obj.div(a, c);
		System.out.println(resdiv);
	}

}
