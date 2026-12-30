class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        if (n1 > n2) return false;

        int[] cnt = new int[26];
        for (int i = 0; i < n1; i++) {
            cnt[s1.charAt(i) - 'a']++;
            cnt[s2.charAt(i) - 'a']--;
        }
        if (allZero(cnt)) return true;

        for (int r = n1; r < n2; r++) {
            cnt[s2.charAt(r) - 'a']--;
            cnt[s2.charAt(r - n1) - 'a']++;
            if (allZero(cnt)) return true;
        }
        return false;
    }

    private boolean allZero(int[] cnt) {
        for (int x : cnt) if (x != 0) return false;
        return true;
    }
}
