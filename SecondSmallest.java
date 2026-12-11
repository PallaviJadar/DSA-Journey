public class SecondSmallest {
    void main() {
        int a = 18;
        int b = 7;
        int c = 12;

        if(a<b && a<c)
            {
            if(b<c)
                {
                IO.println(b);
            }
            else
                {
                IO.println(c);
            }
        }
        else if(b<a && b<c)
            {
            if(a<c)
                {
                IO.println(a);
            }
            else
                {
                IO.println(c);
            }
        }
        else
            {
            if(a<b)
                {
                IO.println(a);
            }
            else
                {
                IO.println(b);
            }
        }
    }
}
