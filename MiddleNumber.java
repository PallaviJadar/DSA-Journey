public class MiddleNumber {
    void main() {
        int a = 10;
        int b = 20;
        int c = 30;
        if(a>b && a<c){
            IO.println(a);
        }
        else if(b>a && b<c){
            IO.println(b);
        }
        else{
            IO.println(c);
        }
    }
}
