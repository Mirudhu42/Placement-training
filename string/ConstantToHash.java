package string;

public class ConstantToHash {
	public static void main(String[] args) {
		String s = "Hello";
		String result=s.replaceAll("[^aeiouAEIOU]","#");
		System.out.println(result);
	}
}
