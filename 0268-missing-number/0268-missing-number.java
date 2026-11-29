class Solution {
    public int missingNumber(int[] nums) {
      int total=0;
      int count=0;
      for(int i=0;i<nums.length;i++){
        total=total+nums[i];
        count++;
      }
      
      int grandtotal=0;
      for(int i=1;i<=count;i++){
       grandtotal=grandtotal+i; 
      }

      int result=grandtotal-total;
      return result;
    }
}