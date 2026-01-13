package StringsQuestions;

import java.util.List;
import java.util.ArrayList;

public class LongestSubstringWithoutRepetingChar {

    public static void main(String[] args) {
        String s = "abcdabcbb";
        int start = 0;
        int end = 0;
        int max_length = 0;
        List<Character> list = new ArrayList<Character>();

        while (end < s.length()) {
            if (!list.contains(s.charAt(end))) {
                list.add(s.charAt(end));
                end++;
                max_length = Math.max(max_length, list.size());
            } else {
                list.remove(Character.valueOf(s.charAt(end)));
                start++;
            }
        }
        System.out.println("max length i :" + max_length);

    }

}
