package Learning;

import java.util.Scanner;

public class task1 {
	public static void main(String[] args) {
		double n, sum = 0.0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an Number : ");
		while(true) {
			n = sc.nextDouble();
			if (n<0.0) {
				break;
			}
			sum = sum + n;
		}
		System.out.println(sum);
		
		
	}

}
