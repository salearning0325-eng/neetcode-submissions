class Solution {
    public int[] getConcatenation(int[] nums) {
        
       //nums=new int[nums.length];
       int[]ans=new int[2*nums.length];

      int i = 0;
      while(i < nums.length) {
        ans[i] = nums[i];
        i++;
      }

      while (i < ans.length) {
        ans[i] = nums[i % nums.length];
        i++;
      }

       return ans;
    }
}