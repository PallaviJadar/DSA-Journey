public class PasswordCheck 
{
    public static boolean getPasswordCheck(char arr[])
    {
       int charCount = 0;
       int digCount = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i] <= 'A' && arr[i] >= 'z')
            {
               charCount++; 
            }
            else
            {
                digCount++;
            }

            if(arr.length >= 8 && digCount >= 1)
                return true;
        }
        return false;
    }
    public static void main(String[] args) 
    {
        char arr[] = {'s','e','c','r','e','t','9','x'};
        boolean count = getPasswordCheck(arr);  
        System.out.println(count);
    }
}
