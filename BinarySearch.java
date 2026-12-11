public class BinarySearch {
    public static int getBinarySearch(int nums[] , int key)
    {
        int left = 0;
        int right = nums.length-1;
        while(left <= right)
        {
            int mid = left+(right - left)/2;
            if(nums[mid] == key)
                return mid;

            if(nums[mid] < key)
                left = mid+1;
            else
                right = mid - 1;
        }
        return -1;
        
    }
    public static void main(String[] args) {
        int nums[] = { 2 , 4 , 6 , 8 , 10 , 12 , 14};
        int key = 10;

        System.out.println("index for key is: "+getBinarySearch(nums, key));
    }
}
