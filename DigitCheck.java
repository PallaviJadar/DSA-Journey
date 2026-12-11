public class DigitCheck 
{
    public static boolean getDigitCount(char[] arr)
    {
        for (int i = 0; i < arr.length; i++)
        {
            if(arr[i]>= '0' && arr[i]<= '9')
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) 
    {
        char[] arr = {'p','a','s','s','1'};
        boolean bool = getDigitCount(arr);
        System.out.println(bool);
    }
}
