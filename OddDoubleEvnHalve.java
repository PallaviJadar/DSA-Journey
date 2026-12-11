import java.util.Arrays;
public class OddDoubleEvnHalve {
    public static int[] getOddDoublEvnHalve(int nums[])
    {
        if(nums == null || nums.length == 0)
            return new int[]{0};

        int[] result= new int [nums.length];
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]%2==0)
            {
                result[j] = nums[i]/2;
                j++;
            }
            else
            {
                result[j] = nums[i]*2;
                j++;
            }
        }
        return Arrays.copyOf(result, j);
    }
    public static void main(String[] args) {
        int[] nums = {4, 7, 10, 3};
        int res[] = getOddDoublEvnHalve(nums);
        System.out.println(Arrays.toString(res));
    }
}
