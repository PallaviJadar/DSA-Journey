public class WhileIfPractice {
    void main() {
        int x=1;
        while(x<=5){
            if(x%2==0){
                IO.println(x +"is Even");
            }
            else{
                IO.println( x +"is Odd");
            }
        x=x+1;
        }
    }
}
