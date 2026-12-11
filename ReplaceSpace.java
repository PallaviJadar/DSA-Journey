import java.util.Arrays;

public class ReplaceSpace 
{
    public static char[] replaceSpaceWthUnderscore(char[]arr)
    {
      for (int i = 0; i < arr.length; i++) 
        {
          if( arr[i] == ' ')
          {
            arr[i] = '_';
          }
        } 
        return arr; 
    }
    public static void main(String[] args) 
    {
        char[] arr = {'h','i',' ','t','h','e','r','e'};
        char[] result = replaceSpaceWthUnderscore(arr);
        System.out.println(Arrays.toString(result));
    }
}
