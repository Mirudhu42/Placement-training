package string;

public class RemoveDuplicateSpaces {

    public static void main(String[] args) {

        String str = "Hello    World     Java";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != ' ' || (i > 0 && str.charAt(i - 1) != ' ')) {

                result = result + ch;
            }
        }

        System.out.println("Removing duplicate spaces: " + result);
    }
}
//The thick brown fox jumps over the lazy dog