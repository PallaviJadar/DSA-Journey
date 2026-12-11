public class DiffOfLargestAndSmallest {
    public static int getDiffOfLargestAndSmallest(int nums[])
    {
        int Large = nums[0];
        int Small = nums[0];
        int sum = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(nums[i]>Large)
                Large = nums[i];
            else if(nums[i]<Small)
                Small = nums[i];
        }
        sum = Large - Small;
        return sum;
        
    }
    public static void main(String[] args) {
        int nums[] = {14 , 3 , 27 , 9 };
        int res = getDiffOfLargestAndSmallest(nums);
        System.out.println(res);

    }
}
