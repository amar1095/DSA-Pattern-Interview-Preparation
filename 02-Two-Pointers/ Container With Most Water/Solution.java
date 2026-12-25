class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        if (height.length <= 1) {
            return maxArea;
        }

        while (left < right) {

            if (height[left] <= height[right]) {
                int area = height[left] * (right - left);
                left++;
                maxArea = Math.max(maxArea, area);
            } else {
                int area = height[right] * (right - left);
                right--;
                maxArea = Math.max(maxArea, area);
            }

        }
        return maxArea;
    }
}
