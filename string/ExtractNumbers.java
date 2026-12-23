package string;

public class ExtractNumbers {

    public static void main(String[] args) {

        String str = "I have 2 books and 15 pens";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {

                result = result + ch;
            }
        }
        System.out.println("Extracted numbers: " + result);
    }
}
