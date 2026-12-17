class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> seen = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (seen.containsKey(s.charAt(i))) {
                seen.put(s.charAt(i), seen.get(s.charAt(i)) + 1);
            } else {
                seen.put(s.charAt(i), 1);
            }
        }
        for (int j = 0; j < t.length(); j++) {
            if (!seen.containsKey(t.charAt(j))) {
                return false;
            }
            seen.put(t.charAt(j), seen.get(t.charAt(j)) - 1);
            if (seen.get(t.charAt(j)) == 0) {
                seen.remove(t.charAt(j));
            }
        }
        return true;
    }
}