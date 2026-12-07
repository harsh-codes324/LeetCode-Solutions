class Solution {
    public int maxArea(int[] height) {
        int maxWater=0;
        int lp=0; 
        int rp=height.length-1;

        while(lp<rp){
            int w=rp-lp;
            int ht=Math.min(height[lp],height[rp]);

            int currWater=w*ht;
            maxWater=Math.max(maxWater,currWater);

            if (height[lp] < height[rp])
            lp = (lp + 1);
            else
            rp = (rp - 1);
            
        }
        return maxWater;
    }
}