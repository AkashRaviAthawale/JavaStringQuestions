package StringsQuestions;

public class FindIndexOfFirstOccurenceInAString {

    public static void main(String[] args) {
        String haystack = "aadbutsad";
        String needle = "sad";
        System.out.println(strStr(haystack, needle));

    }

    public static int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);
    }

}
