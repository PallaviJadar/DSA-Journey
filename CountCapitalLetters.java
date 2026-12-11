public class CountCapitalLetters 
{
    public static int getCountCapLetters(char arr[])
    {
        int count = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i]>='A' && arr[i]<='Z')
            // if(arr[i]>=65 && arr[i]<= 90)
            {
              count++;
            }
        }
        return count;
    }
 public static void main(String[] args) 
 {
    char arr[] = {'I','n','d','i','a','N','o','1'};
    int count = getCountCapLetters(arr);
    System.out.println(count);
 }   
}
