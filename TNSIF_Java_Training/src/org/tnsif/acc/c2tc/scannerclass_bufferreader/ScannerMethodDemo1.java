package org.tnsif.acc.c2tc.scannerclass_bufferreader;
import java.util.*;

public class ScannerMethodDemo1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Student Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter Student ID:");
		int id=sc.nextInt();
		
		System.out.println("Student_Name:"+name);
		System.out.println("Student_ID:"+id);
		sc.close();
	}

}
