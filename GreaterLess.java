import java.util.Arrays;

public class GreaterLess {
    public static int[] getGreatAndLessNum(int nums[])
    {
        int res[] = new int[nums.length];
        int idx = 0;
        for(int i = 0; i < nums.length ; i++)
        {
            if(nums[i] > 50 && nums[i]< 100)
            {
                res[idx] = nums[i];
                idx++;
            }
        }
        return Arrays.copyOf(res, idx);
    }
    public static void main(String[] args) {
        int nums[] = {50 , 62, 67, 70 , 25, 30};
        int result[] = getGreatAndLessNum(nums);
        System.out.println(Arrays.toString(result));
    }
}
