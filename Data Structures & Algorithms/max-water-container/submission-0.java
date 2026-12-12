class Solution {
    public int maxArea(int[] heights) {


        int largestArea = 0;

        int left = 0;
        int right = heights.length - 1;

        while(left < right){

            int width = right - left;
            int height = Math.min(heights[right], heights[left]);
            int score = width * height;
            if(score > largestArea){
                largestArea = score;
            }

            if(heights[left] < heights[right]){
                left ++;
                continue;
            }else if(heights[left] > heights[right]){
                right--;
                continue;
            }

            left ++;
            right --;

        }

        return largestArea;
        
    }
}
