class Solution {
    public int specialArray(int[] nums) {
        int n = nums.length;
        for(int i=1;i<=n;i++){
            int c=0;
            for(int num : nums){
                if(num>=i){
                    c++;
                }
            }
            if(c==i){
                return i;
            }
        }
        return -1;
    }
}