public class riangleType {
    void main() {
        int a = 5;
        int b = 5;
        int c = 5;

        if(a==b && b==c && a==c){
            IO.println("Equilateral");
        }
        else if (a==b || b==c || a==c ) {
            IO.println("Isosceles");
            
        }
        else {
            IO.println("Scalene");
        }
    }
}
