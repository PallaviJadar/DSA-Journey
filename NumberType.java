public class NumberType {
    void main() {
        int number = 18;
        if(number%2==0 && number%3==0)
        {
            IO.println(" Divisible by both ");
          }
          else if (number%2==0 ) {

            IO.println("The Number "+number +","+ "is Divisible only by 2");
              
          }
          else if(number%3==0)
          {
            IO.println("Divisible only by 3");
          }
          else {
            IO.println("Not divisible by either");
          }
    }
}
