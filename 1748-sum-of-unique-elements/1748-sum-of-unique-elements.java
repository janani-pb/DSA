class Solution {
    public int sumOfUnique(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int l=0;
        int s=0;
        for(int r=1;r<=n;r++){
            if(r==n || nums[l]!=nums[r] ){
                if(r-l==1){
                    s+=nums[l];}
                l=r;
            }
        }
        return s;
    }
}