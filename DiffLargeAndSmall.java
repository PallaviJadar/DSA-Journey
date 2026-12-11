public class DiffLargeAndSmall {
    public static int getDiffLargeSmall(int nums[])
    {
        if(nums == null || nums.length ==0)
            return 0;
        int large = nums[0];
        int small = nums[0];
        int result ;
        for(int i = 1;i<nums.length;i++)
        {
            if(nums[i]>large)
            {
                large = nums[i];
            }
            else if(nums[i]<small){
                small = nums[i];
            }
            
        }
        result = large-small;
        return result;
    }
    public static void main(String[] args) {
        int nums[] ={14,3,27,9};
        int res = getDiffLargeSmall(nums);
        System.out.println(res);
    }
}
