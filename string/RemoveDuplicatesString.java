package string;

public class RemoveDuplicatesString {
	public static void main(String[] args) {
		String s="Programming";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1){//-1 the character is not found in result 
				result=result+ch;
			}
		}
		System.out.println(result);
	}
}
