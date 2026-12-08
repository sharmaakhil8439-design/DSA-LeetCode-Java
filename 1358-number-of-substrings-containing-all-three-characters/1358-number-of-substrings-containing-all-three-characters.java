import java.util.*;

class Solution {
    public int numberOfSubstrings(String s) {

        int n = s.length();
        int l = 0, count = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for (int r = 0; r < n; r++) {

            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() == 3) {

                count += n - r;

                char left = s.charAt(l);

                map.put(left, map.get(left) - 1);

                if (map.get(left) == 0) {
                    map.remove(left);
                }

                l++;
            }
        }

        return count;
    }
}