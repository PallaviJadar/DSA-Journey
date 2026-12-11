public class ReverseArrayOpt
{
    public static void getReverse(int nums[])
    {
        int first=0;
        int last = nums.length-1;
        int temp;
        while(first < last)
        {
            temp = nums[last];
            nums[last] = nums[first];
            nums[first] = temp;

            first++;
            last--;
            
        }
    }
    public static void main(String[]args)
    {
        int nums[] = {2 , 4 , 6, 8 ,10};
        getReverse(nums);
        for(int x:nums)
        {
            System.out.print(x + " ");
            
        }
        System.out.println();
    }
}