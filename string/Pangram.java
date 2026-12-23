package string;
import java.util.*;
public class Pangram {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a sentence:");
	String s=sc.nextLine();
	s=s.toLowerCase();
	boolean pangram=true;
	for(char ch='a';ch<='z';ch++) {
		if(s.indexOf(ch)==-1) {
			pangram=false;
			break;
		}
	}
	if(pangram) {
		System.out.println("It is a pangram");
	}
	else {
		System.out.println("Not pangram");
	}
	}	
}
