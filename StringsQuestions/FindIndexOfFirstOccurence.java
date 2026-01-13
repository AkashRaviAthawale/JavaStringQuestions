package StringsQuestions;

class FindIndexOfFirstOccurence {
    public static void main(String[] args) {

        System.out.println(StrStr("aadbutsad", "sad"));
    }

    public static int StrStr(String heystack, String needle) {
        for (int i = 0; i < heystack.length() - needle.length() + 1; i++) {
            if (heystack.charAt(i) == needle.charAt(0)) {
                if (heystack.substring(i, needle.length() + i).equals(needle)) {
                    return i;
                }
            }

        }
        return -1;
    }

}
