class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int l=0,r=1;
        boolean isdup=false;
        while(r<n){
            if(nums[l]==nums[r]){
                isdup=true;}
                l++;
                r++;
        }
        if(isdup){
            return true;
        }
        else{
            return false;
        }
    }
}