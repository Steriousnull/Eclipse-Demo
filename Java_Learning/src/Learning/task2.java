package Learning;

public class task2 {
	public static void main(String[] args) {
		outerloop:
		for(int i=1;i<=5;i++) {
			innerloop:
			for(int j=1;j<=5;j++) {
				if(i==3 && j==3) {
					break innerloop;
				}
				System.out.print("*");
			}
			System.out.print("\n");
		}
	}

}
