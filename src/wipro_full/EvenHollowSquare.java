package wipro_full;

import java.util.Scanner;

public class EvenHollowSquare {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int num = 2;
		int n = s.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i == 1 || i == n || j == 1 || j == n) {
					System.out.print( num);
				}else {
					System.out.print("  ");
				}
				num += 2;
			}
			System.out.println();
		}
		s.close();
	}

}
