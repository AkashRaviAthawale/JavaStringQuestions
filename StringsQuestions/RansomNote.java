package StringsQuestions;

public class RansomNote {

    public static void main(String[] args) {

        String RansomNote = "aa";
        String Magzine = "aab";
        System.out.println(cancosustruct(RansomNote, Magzine));

    }

    public static boolean cancosustruct(String RansomNote, String Magzine) {
        int[] count = new int[26];

        for (char c : Magzine.toCharArray()) {
            count[c - 'a']++;
        }

        for (char c : RansomNote.toCharArray()) {
            if (count[c - 'a'] == 0) {
                return false;
            }
            count[c - 'a']--;
        }

        return true;
    }

}
