
import java.util.Arrays;

public class CountVowelsAndConstant
{
    public static int[] countVowelConstant(char arr[])
    {
       int Vowelcount = 0 ;
       int Constcount = 0;
    //    int result [] = new int[arr.length];
        for(int i=0 ; i<arr.length ; i++ )
        {
            if(arr[i] == 'a'|| arr[i] == 'e'|| arr[i] =='i'|| arr[i] =='o'||arr[i] =='u')
            {
                Vowelcount++;
            }
            else
            {
                Constcount++;
            }
        }
        return new int[]{Vowelcount , Constcount};
    }
    public static void main(String[] args) 
    {
        char[] arr = {'a', 'p', 'p', 'l', 'e'};
        int[] result  = countVowelConstant(arr);
        System.out.println(Arrays.toString(result));
    }
}