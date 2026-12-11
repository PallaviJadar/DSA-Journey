public class NumberCheck {
    void main() {
        int num = 15;
        if(num>0 && num%2==0){
            IO.println("Positive and Even");
        }else if(num>0 && num%2!=0){
             IO.println("Positive and Odd");
        }else if(num<0){
            IO.println("Negative");
        }else{
            IO.println("Zero");
        }
    }
}
