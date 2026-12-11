public class ArrQues1 {
    public static boolean isValueAppearTwice(int[] nums){
        int count = 0 ;
        for(int i=0;i<nums.length;i++)
        {
            for(int j = i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                    return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3,1};
        isValueAppearTwice(nums);
        boolean res = isValueAppearTwice(nums);
        System.out.println(res);
    }



    
}
