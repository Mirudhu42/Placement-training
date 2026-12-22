package string;

import java.util.Scanner;

public class VaildateEmailAddres {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter email address");
		String email=sc.nextLine();
		if(email.matches("[a-z0-9]+@[a-z.]+\\.[a-zA-Z]{2,}")) {
			System.out.println("Valid email address");
		}else {
			System.out.println("Invalid");
		}
}
}
