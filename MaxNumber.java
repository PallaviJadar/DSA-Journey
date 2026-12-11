public class MaxNumber 
{
    int great(int a , int b)
    {
        if(a>b)
        return a;
    else
        return b;
    }

    void main() 
    {
        MaxNumber mx = new MaxNumber();
        int great= mx.great(25,40);
        IO.println(great);
    }
}
