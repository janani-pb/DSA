class Solution {
    public int secondHighest(String s) {
        String digits = s.replaceAll("\\D","");
        char [] string = digits.toCharArray();
        Arrays.sort(string);
        int large=-1;
        int second=-1;
        for(int i=0;i<string.length;i++){
            int digit = string[i] - '0';
            if(digit>large){
                second=large;
                large=digit;
            }
        }
        return second;
    }
}
