class Solution {
    public boolean check(int[] nums) {
        boolean isdup=false;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i] > nums[(i+1)%n]){
                if(isdup) return false;
                isdup=true;
            } 
        }
        return true;
    }
}