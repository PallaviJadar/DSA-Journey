class Pattern1{
    void main(){
        int i , j;
        for(i=1;i<=5;i++){
            for(j=5;j>=i;j--){
                IO.print("*");
            }
            IO.println("");
        }
    }
}