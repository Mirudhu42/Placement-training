package string;


public class NumberOfDigits {

    public static void main(String[] args) {

        String str = "Hello123World45";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
    }
}
