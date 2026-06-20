package wipro_full;

import java.util.*;

public class Leap {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.print("Enter the year: ");
		int n = s.nextInt();
		String category = "Leap Year";
		boolean confirm = ((n%400==0) || (n%4==0 && n%100 !=0)) ? true : false;
		String result = confirm ? "" : "Not";
		System.out.println(n + " is " + result + " a " + category +".");
		s.close();
	}

}