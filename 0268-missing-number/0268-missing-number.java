class Solution {
    public int missingNumber(int[] nums) {
      int total=0;

      for(int i=0;i<nums.length;i++){
        total=total+nums[i];
      }
      
      int n=nums.length;
      int grandtotal=n*(n+1)/2;
     

      return grandtotal-total;
    
    }
}