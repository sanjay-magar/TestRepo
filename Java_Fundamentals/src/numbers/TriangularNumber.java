package numbers;

import java.util.Scanner;

//sum of all natuaral numbers
public class TriangularNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Provide Input: ");//5
		long n=sc.nextLong();
		
		System.out.println("Sum of Natuaral Num: "+ n*(n+1)/2);
	}

}
