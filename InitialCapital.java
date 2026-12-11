import java.util.Arrays;

public class InitialCapital 
{
    public static char[] getCapitalOfInitial(char[] arr)
    {
        char result[] = new char[arr.length];
        int ch = 0;

        for (int i = 0; i < arr.length; i++) 
        {
            result[ch] = (char)(arr[0] - 32 );
            result[ch] = (char)(arr[arr.length-1] -32);
            ch++;
        }
        return result;
    }
    public static void main(String[] args) 
    {
        char arr[] = {'r','a','h','u','l',' ','d','r','a','v','i','d'};
        char res[]=getCapitalOfInitial(arr);
        System.out.println(Arrays.toString(res));
    }
}
