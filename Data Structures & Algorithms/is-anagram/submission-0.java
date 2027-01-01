class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> mp = new HashMap<>();
        HashMap<Character, Integer> mp1 = new HashMap<>();
        for (char x : s.toCharArray()) {
            mp.put(x, mp.getOrDefault(x, 0) + 1);
        }
        for (char x : t.toCharArray()) {
            mp1.put(x, mp1.getOrDefault(x, 0) + 1);
        }
        if (mp.equals(mp1)) return true;
        return false;
    }
}