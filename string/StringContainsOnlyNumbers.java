package string;

public class StringContainsOnlyNumbers {
	public static void main(String[] args) {
		String s="12354";
		if(s.matches("[0-9]+")) {
			System.out.println("Only Numbers");
		}else {
			System.out.println("Not Only Numbers");
		}
		String s1="Hello";
		if(s1.matches("[a-zA-Z]+")) {
			System.out.println("Only Alphabets");
		}else {
			System.out.println("Not Only Alphabets");
		}
	}

}
