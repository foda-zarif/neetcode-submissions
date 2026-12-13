class Solution {
    public int maxArea(int[] heights) {
        int maxArea = Integer.MIN_VALUE;
        int leftP = 0; 
        int rightP = heights.length -1;
        while(leftP<rightP)
        {
            int currentArea = Math.min(heights[leftP], heights[rightP])* (rightP-leftP);
            maxArea = Math.max(maxArea, currentArea);
            if(heights[leftP] > heights[rightP])
            {   
                rightP--;
            }else {
                leftP++;
            }
        }

        return maxArea;
    }
}
