package StringsQuestions;

public class validPalidrome {

    public static void main(String[] args) {
        String s = "MaAm";
        System.out.println(isPalidrome(s));
    }

    public static boolean isPalidrome(String s) {
        s = s.toLowerCase().replaceAll("[^A-Za-z0-9]", " ");

        int i = 0;
        int j = s.length() - 1;
        while (i <= j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}