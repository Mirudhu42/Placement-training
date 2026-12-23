package string;


public class CountSpecialCharacters {

    public static void main(String[] args) {

        String str = "Hello@123#World!";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!((ch >= 'A' && ch <= 'Z') ||
                  (ch >= 'a' && ch <= 'z') ||
                  (ch >= '0' && ch <= '9'))) {

                count++;
            }
        }

        System.out.println("Number of special characters: " + count);
    }
}