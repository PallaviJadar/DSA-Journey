public class PalindromeNumber
{
    public static void checkPalindromeNumber(int num)
    {
        int temp = num;
        int rev = 0;
        
        while(num>0)
        {
            int dig = num % 10;
            rev = rev*10+dig;
            num = num/10;
        }
        if(temp == rev)
        {
            System.out.println(temp+" is Palindrome");
        }else{
            System.out.println(temp+" is Not Palindrome");
        }
    }
    public static void main(String[] args) {
        checkPalindromeNumber(0);
    }
}