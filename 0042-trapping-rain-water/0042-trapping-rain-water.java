class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l =0;
        int r=n-1;
        int lm =0,rm=0,water=0;
        while(l<r){
        if(height[l]<height[r]){
            lm=Math.max(lm,height[l]);
            water += lm-height[l];
            l++;
        }
        else{
            rm=Math.max(rm,height[r]);
            water += rm-height[r];
            r--;
        }}
        return water;
    }
}