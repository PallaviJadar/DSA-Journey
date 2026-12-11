public class WordsSeparateBySingleSpace 
{
    public static int getWordsSepBySingSpace(char[] arr)
    {
        int count = 1;
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i] == ' ')
            count++;
        }
        return count;
    }
    public static void main(String[] args) 
    {
        char[] arr = {'I',' ','l','o','v','e',' ','J','a','v','a'};
        int count = getWordsSepBySingSpace(arr);
        System.out.println(count);
    }
}
