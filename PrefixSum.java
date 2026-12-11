public class PrefixSum {
    public static void getPrefixSum(int nums[])
    {
        int maxSum=0;
        int prefix[] = new int[nums.length];
        prefix [0] = nums[0];
        //calculate prefix array
        for(int i = 1; i<prefix.length;i++)
        {
            prefix[i] = prefix[i-1]+nums[i];
        }

        for(int i =0;i<nums.length;i++)
        {
        
            for(int j = i;j<nums.length;j++)
            {
            
                int currSum = i==0? prefix[j]:prefix[j] - prefix[i-1];
                
                if(maxSum < currSum)
                {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " +maxSum);
    }
    public static void main(String[] args) {
        int nums[] = {1 , -2 , 6 , -1 , 3};
        getPrefixSum(nums);
    }
}
