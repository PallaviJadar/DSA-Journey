public class SumOfEvenPos {
    public static int getSumOfEvnPos(int nums[])
    {
        if(nums == null || nums.length == 0)
            return 0;
        int sum = 0;
        for(int i = 0 ; i < nums.length ; i+=2)
        {
            sum = sum + nums[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int nums[] = {10,3,20,7,30};
        int sum = getSumOfEvnPos(nums);
        System.out.println(sum);
    }
}
