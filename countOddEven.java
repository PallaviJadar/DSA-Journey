import java.util.Arrays;
public class countOddEven
{
    public static int[] countOddAndEven(int nums[])
    {
        if(nums == null || nums.length ==0)
            return new int[]{0,0};

        int odd = 0 ;
        int even = 0;
        for(int i = 0 ;i<nums.length ; i++)
        {
            if(nums[i]%2==0)
            {
                even++;
            }else{
                odd++;
            }
        }
        return new int[]{odd,even};
    }
    public static void main(String[] args) {
        int[] nums = {3,8,5,12,7};
        int[] count = countOddAndEven(nums);
        System.out.println(Arrays.toString(count));
        
    }
}