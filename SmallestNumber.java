public class SmallestNumber
 {
    void main() 
    {
        int a = 35;
        int b = 18;
        int c = 27;
        if(a<b && a<c) 
        {
                IO.println(a);
        }
        else if(b<a && b<c)
        {
            IO.println(b);
        }
        else{
            IO.println(c);
        }
    } 
}
