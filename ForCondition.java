public class ForCondition {
    void main() {
        int sum=0;
        for(int i=1;i<=6;i++){
            if(i%2==0){
                sum=sum+i;
            }
            else{
                sum=sum-i;
            }
        IO.println(sum);
        }
    }
}
