class Solution {
    public boolean isPalindrome(int x) {
      if(x<0){
        return false;
      }
      int reverse=0;
      int original=x;
      while(original!=0){
        int temp=original%10;
        reverse=reverse*10+temp;
       original=original/10;
      }

      if(x==reverse){
        return true;
      }

      return false;
    }
}