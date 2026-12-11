public int countEven(int[] nums) {
   int count = 0 ;
   for(int i = 0; i < nums.length ; i++)
   {
    if(arr[i] % 2 == 0)
    {
        count++;
    }
   }
   return count;
}



public static int countGreater(int nums[])
{
    int count = 0;
    for(int i = 0;i <nums.length;i++)
    {
        if(nums[i]>5)
        {
            count++;
        }
    }
    return count;
}