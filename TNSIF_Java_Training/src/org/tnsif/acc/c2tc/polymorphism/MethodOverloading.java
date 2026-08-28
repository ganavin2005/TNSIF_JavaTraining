package org.tnsif.acc.c2tc.polymorphism;
class Calculator {

	int add(int a,int b)
	{
		return a+b;
	}
	double add(double m,double n)
	{
		return m+n;
	}
	int add(int x,int y,int z)
	{
		return x+y+z;
	}
public class MethodOverriding {
	public static void main(String[] args) {
		Calculator calci=new Calculator();
		System.out.println("Two integers sum "+calci.add(1, 3));
		System.out.println("Two double datatype sum "+calci.add(3.5,5.6));
		System.out.println("Three integres sum "+calci.add(3, 6,8));
	 

	}

}
}
