package Learning;

import java.util.Scanner;

public class Task_4_array_loops {
	public static void main(String[] args) {
		int [] a= {1,2,3,9,5,6};
		
		
		
		int[] s = new int[6];
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter an Number : ");
		for(int i=0;i<s.length;i++) {
			s[i] = sc.nextInt();
		}
		System.out.println("Your array is : ");
		for(int i=0;i<s.length;i++) {
			System.out.println(s[i]);	
		}
	
	}

}
