
public class CountRepeatedChar {
    public static int getCountRepeatedChar(char[] arr)
    {
        int count = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i] == 'a')
            {
                count++;
            }        
        }
        return count;
    }
    public static void main(String[] args) 
    {
        char[] arr = {'b','a','n','a','n','a'};
        int count = getCountRepeatedChar(arr);
        System.out.println(count);
    }
}
