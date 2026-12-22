package string;
import java.util.regex.*;

public class RemoveSpecialCharacters {
	public static void main(String[] args) {
		String s="Hello@123#Java";
		String result=s.replaceAll("[^a-zA-Z0-9]","");//^-Not It replaces all except the given pattern
		System.out.println(result);
	}

}
