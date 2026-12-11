import java.util.Arrays;

public class EveryCapsLetter 
{
    public static char[] getCapLetter(char[] arr)
    {
        char result[] = new char[arr.length];
        int ch = 0;
        for (int i = 0; i < arr.length; i++)
        {
            result[ch] = (char)(arr[i]-32);
            ch++;
        }
        return result;
    }
    public static void main(String[] args) 
    {
        char[] arr ={'c','o','d','e'};
        char res[] = getCapLetter(arr);
        System.out.println(Arrays.toString(res));
    }
}
