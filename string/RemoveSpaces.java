package string;

public class RemoveSpaces {

    public static void main(String[] args) {

        String str = "Hello World Java Programming";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != ' ') {
                result = result + ch;
            }
        }

        System.out.println("Removing spaces: " + result);
    }
}
