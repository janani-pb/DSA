class Solution {
    public int minMovesToMakePalindrome(String s) {
        char[] str = s.toCharArray();
        int n = str.length;
        int l = 0, r = n - 1;
        int moves = 0;

        while (l < r) {
            if (str[l] == str[r]) {
                l++;
                r--;
                continue;
            }

            int k = r;
            while (k > l && str[k] != str[l]) {
                k--;
            }

            if (k == l) {
                char temp = str[l];
                str[l] = str[l + 1];
                str[l + 1] = temp;
                moves++;
            } else {
                for (int i = k; i < r; i++) {
                    char temp = str[i];
                    str[i] = str[i + 1];
                    str[i + 1] = temp;
                    moves++;
                }
                l++;
                r--;
            }
        }

        return moves;
    }
}
