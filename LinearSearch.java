public class LinearSearch {
    public static int getLargest(int nums[])
    {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int x : nums)
        {
            if(largest < x)
                largest = x;

            if(smallest > x)
                smallest = x;
        }
        System.out.println("smallest :" + smallest);
        return largest;
    }
    public static void main(String[] args) {
        int nums[] = { 1 , 2 , 6 , 3 , 5 };
        int large = getLargest(nums);
        System.out.println("largest :"+large);

    }
}
