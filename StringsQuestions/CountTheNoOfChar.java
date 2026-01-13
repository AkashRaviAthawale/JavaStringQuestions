package StringsQuestions;

public class CountTheNoOfChar {

    public static void main(String[] args) {

        String str = "Akash RAvi Athawale";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                count++;
            }
        }
        System.out.println("number of character in a string are : " + count);

    }

}
