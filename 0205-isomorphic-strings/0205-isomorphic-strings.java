class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n = s.length();

        int[] fingerprintS = new int[n];
        int[] fingerprintT = new int[n];
        Map<Character, Integer> seenS = new HashMap<>();
        Map<Character, Integer> seenT = new HashMap<>();
        int idS = 0;
        int idT = 0;
        for (int i = 0; i < n; i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);
            if (!seenS.containsKey(charS)) {
                seenS.put(charS, idS++);
            }
            fingerprintS[i] = seenS.get(charS);
            if (!seenT.containsKey(charT)) {
                seenT.put(charT, idT++);
            }
            fingerprintT[i] = seenT.get(charT);
            if (fingerprintS[i] != fingerprintT[i]) {
                return false;
            }
        }
        return true;
    }
}
