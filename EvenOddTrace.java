public class EvenOddTrace {
   void main() {
       int x=5;
       int i;
    for(i=1;i<=4;i++){
        if(i%2==0){
            x=x+i;
        }
        else
            {
            x=x-i;
        }
        IO.println(x);
    }
   }
}
