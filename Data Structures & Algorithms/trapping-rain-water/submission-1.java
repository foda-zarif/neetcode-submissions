class Solution {
    public int trap(int[] height) {
        int maxWater = 0;
        int leftP = 0;
        int rightP = height.length -1;
        int rightMax = 0;
        int leftMax = 0;

        while(leftP < rightP)
        {
            if(height[leftP] > height[rightP])
            {
                rightMax = Math.max(rightMax,height[rightP]);
                maxWater += rightMax - height[rightP];
                rightP--;
                
            }else {
                leftMax = Math.max(leftMax, height[leftP]);
                maxWater += leftMax - height[leftP];
                leftP++;
            }
        }
        return maxWater;
    }
}
