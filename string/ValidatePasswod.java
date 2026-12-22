package string;
import java.util.regex.*;
import java.util.*;

public class ValidatePasswod {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter password");
		String password=sc.nextLine();
		if(password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[^A-Za-z0-9]).{8,}$")){//^- starting of the password
			System.out.println("Valid password");//&-ending of the password
		}else {
			System.out.println("Invalid");
}
}
}
