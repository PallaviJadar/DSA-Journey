public class LargestOfThree {
    void main() {
        int a = 25;
        int b = 40;
        int c = 15;

        if(a>b && a>c){
            IO.println(a);
        }else if(b>a && b>c){
            IO.println(b);
        }else {
            IO.println(c);
        }
    }
}
