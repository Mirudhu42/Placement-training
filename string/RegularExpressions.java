package string;
import java.util.regex.*;

public class RegularExpressions {
	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("\\D+");//Search whether number 0-9 exists
		Matcher m =p.matcher(s);//Compares string s with p
		if(m.find()) {//Checks whether the pattern exists in string
			System.out.println("Number found:" +m.group());
		}
		//In pattern'+' prints 1 or more values
		//In pattern'*' prints 0 or more values
	}

}
