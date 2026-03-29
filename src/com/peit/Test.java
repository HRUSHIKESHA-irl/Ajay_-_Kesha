package com.peit;

public class Test {
		
		public int mult(int p, int q, int r)
		{
			return(p * q * r);
		}
	
		static int add(int p, int q, int r)
		{
			return(p + q+ r);
		}
		public void display()
		{
			System.out.println("Hrushikesha");
		}
		protected int gamma(int p, int q) 
		{
			return(p + q);
		}

	public static void main(String[] args) {
		
		int p = 45;
		int q = 50;
		int r = 60;
		
		Test objective = new Test(); // object created for Test Class
		
		Simple obj = new Simple();  // Object of Class -----> Simple
		
		Docfile key = new Docfile(); // object of Class ----> Docfile
		
		
		//Paerent class is 
		
		System.out.println(add(p, q, r)); // we have got result of static 
		System.out.println(objective.mult(p, q, r)); //(public ---- within Class)
		objective.display(); // why we are calling directly becouse alredy inmethod we wote print statment can call directly
		System.out.println(obj.getsquare(p)); // we have use case of int com.peit.Simple.getsquare and solved p*p (Public --within package)
		System.out.println(key.name); // (Default is accessed within package)
		System.out.println(objective.gamma(p, q)); // Protected within the Class 
		

	}

}
