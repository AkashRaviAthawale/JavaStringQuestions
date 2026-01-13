package StringsQuestions;

public class CheckBalancedString {

    public static void main(String[] args) {

        String num = "3234";
        System.out.println(IsBalanced(num));
    }

    public static boolean IsBalanced(String num) {
        int evensum = 0;
        int oddsum = 0;

        for (int i = 0; i < num.length(); i++) {
            if (i % 2 == 0) {
                evensum += num.charAt(i);
            } else {
                oddsum += num.charAt(i);
            }
        }

        return oddsum == evensum;

    }

}
