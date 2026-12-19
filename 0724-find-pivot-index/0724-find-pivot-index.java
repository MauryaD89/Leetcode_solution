class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum=0;
        int index;
        for(int i=0;i<nums.length;i++){
            totalSum=totalSum+nums[i];
        }

        int leftSum=0;

        for(int i=0;i<nums.length;i++){
            int rigthSum=totalSum-leftSum-nums[i];

            if(leftSum==rigthSum){
                return i;
            }else{
                leftSum+=nums[i];
            }

            
        }
        return -1;
    }
}