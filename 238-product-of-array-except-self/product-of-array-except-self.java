class Solution {
    public int[] productExceptSelf(int[] nums) 
    {
         int n=nums.length;
        int prefix =1;
        int suffix=1;
        int[] answer=new int[n];

        
        for(int i=0; i<nums.length; i++)
        {
           answer[i]=prefix;
           prefix=prefix*nums[i];
        }
        for(int i=n-1;i>=0;i--)
        {
            answer[i]=answer[i]*suffix;
            suffix=suffix*nums[i];
        }
        return answer;
    }
   
}
