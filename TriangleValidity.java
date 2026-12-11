public class TriangleValidity {
    void main() {
        int a = 5;
        int b = 6;
        int c = 7;

        if(a+b>c && a+c>b && b+c>a){
            IO.println("Valid Triangle");
        }else{
            IO.println("Not Valid");
        }
    }
}
