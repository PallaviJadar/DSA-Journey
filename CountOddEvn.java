import java.util.Arrays;

public class CountOddEvn {
    public static int[] EvnOddCount(int nums[]){
        int Evncount = 0; int OddCount = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(nums[i]%2 == 0)
            {
                Evncount++;
            }
            else{
                OddCount++;
            }
        }
        return new int[]{OddCount,Evncount};
        
    }
    public static void main(String[] args) 
    {
        int nums[] ={3 , 8 , 5 , 12 , 7};
        int res[] = EvnOddCount(nums);
        System.out.println(Arrays.toString(res));
    }
}
