import java.util.Arrays;

public class ReverseArray {
    public static int[] reverseArray(int nums[])
    {
        int res[] = new int[nums.length];
        int i = 0;
        for( int x : nums)
        {
            res[nums.length - 1 - i] = x;
            i++;
        }
        return res;
        
    }
    public static void main(String[] args) {
        int nums[] = { 2 , 4 , 6 , 8 , 10};
        int result[] = reverseArray(nums);
        System.out.println(Arrays.toString(result));
    }
}
