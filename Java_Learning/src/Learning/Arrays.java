package Learning;

import java.util.Scanner;

public class Arrays {
	public static void main(String[] args) {
		int [] a = new int[6];
		System.out.println("Enter 6 Elements : ");
		
		Scanner sc = new Scanner (System.in);
		for(int i=0;i<6;i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println(a[1]);
		
		
	}

}
