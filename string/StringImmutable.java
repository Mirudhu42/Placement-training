package string;

public class StringImmutable {
	public static void main(String[] args) {
		String s="Hello";
		s=s.concat("World");
		System.out.println(s);
}
}