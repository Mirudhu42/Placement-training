package string;

public class stringbuffer {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Java");
		sb.append("Programming");
		sb.insert(4, "Language");
		System.out.println(sb);
	}
}
