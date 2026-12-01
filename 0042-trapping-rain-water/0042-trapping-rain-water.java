class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxleft = 0;
        int maxright= 0;
        int co = 0;
        while(left<right){
            if(height[left]<height[right]){
                if(height[left]>maxleft){
                    maxleft = height[left];
                }
                else{
                    co += maxleft - height[left];
                }
                left++;
            }
            else{
                if(height[right]>maxright){
                    maxright = height[right];
                }
                else{
                    co += maxright - height[right]; 
                }
                right--;
            }
        }
        return co;
    }
}