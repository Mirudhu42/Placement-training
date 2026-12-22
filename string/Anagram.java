package string;
import java.util.*;
import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		//String s1="listen";
		//String s2="silent";
		char a[]=s1.toCharArray();//Changes string to character array
		char b[]=s2.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		if(Arrays.equals(a, b)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
		
	}

}
