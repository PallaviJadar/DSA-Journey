public class AgeCheck {
    void main() {
        int age = 20;
        if(age<13){
            IO.println("Child");
        }else if(age>=13 && age<=19){
            IO.println("Teenager");
        }else if(age>=20){
            IO.println("Adult");
        }else{
            IO.println("Age is not valid ");
        }
    }
}
