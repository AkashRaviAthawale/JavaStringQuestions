package StringsQuestions;

import java.util.HashMap;
import java.util.Map;

public class IsomorphicString {

    public static void main(String[] args) {

        String s = "Foop";
        String t = "baaK";

        System.out.println(isIsomorphicString(s, t));

    }

    public static boolean isIsomorphicString(String s, String t) {

        s = s.toLowerCase().replaceAll("[^A-Za-z0-9]", " ");
        t = t.toLowerCase().replaceAll("[^A-Za-z0-9]", " ");

        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Character> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char original = s.charAt(i); 
            char replacement = t.charAt(i);

            if (!map.containsKey(original)) { 
                if (!map.containsValue(replacement))
                    map.put(original, replacement);

                else
                    return false;

            } else {
                char mappedChar = map.get(original);
                if (mappedChar != replacement) {
                    return false;
                }
            }

        }
        return true;
    }
}