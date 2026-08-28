package org.tnsif.acc.c2tc.javabasics;

public class Variable_demo {
	int price=10;
	
    void print()
    {
    	String msg="hello";
        System.out.println(msg);
    }
        
    static String message="Hello Students";
        
    public static void main(String[] args) {
    	Variable_demo obj=new Variable_demo();
        System.out.println(obj.price);
        obj.print();
        System.out.println(message);
  
	}

}
