public class CountInRange {
    public static int countRange(int nums[])
    {
        if(nums ==null|| nums.length ==0)
            return 0;
        int count = 0;
        for(int i =0 ; i < nums.length;i++)
        {
            if(nums[i]>5 && nums[i] <15)
            {
                count++;
            }
        }
        return count;
    }


    public static int countGreaterThanPrevious(int[] nums)
{
    if(nums == null || nums.length == 0)
        return 0;
    int count =0;
    for(int i = 1;i < nums.length ; i++)
    {
        if(nums[i]>nums[i-1])
            count++;
    }
    return count;
}



public static int countEVenGreater(int nums[])
{
    if(nums == null || nums.length == 0)
        return 0;

    int count = 0;
    for(int i = 0; i< nums.length ; i++)
    {
        if(nums[i] % 2 == 0 && nums[i]>10)
        {
            count++;
        }
    }
    return count;
}

public static int countLocalPeaks(int nums[])
{
    if(nums == null || nums.length == 0)
        return 0;
    int count = 0;
    for(int i = 1; i<nums.length-1;i++)
    {
        if(nums[i]>nums[i-1]&&nums[i]>nums[i+1])
            count++;
    }
    return count;
}

public static void main(String[] args) {
// int[] nums = {10, 11, 12, 14, 15, 18};
// int count = countEVenGreater(nums);
// System.out.println(count);

// int[] nums = {3, 5, 4, 8, 6, 9};
// int count = countGreaterThanPrevious(nums);
// System.out.println(count);

// int[] nums = {1, 5, 3, 4, 6, 2};
int[] nums = {4,9,2};
int countPeak = countLocalPeaks(nums);
System.out.println(countPeak);
}
}

