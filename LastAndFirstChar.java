
import java.util.Arrays;

public class LastAndFirstChar 
{
    public static char[] getFirstAndLastChar(char arr[])
    {
       return new char[]{arr[0],arr[arr.length-1]};
    }
    public static void main(String[] args) 
    {
        char arr[] = {'I','n','d','i','a','N','o','1'};
        char res[] = getFirstAndLastChar(arr);
        System.out.println(Arrays.toString(res));
    }
}
