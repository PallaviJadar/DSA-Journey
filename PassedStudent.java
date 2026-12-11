public class PassedStudent {
    public static int getPassedStudent(int marks[])
    {
        if(marks == null || marks.length ==0)
            return 0;
        int Passedcount=0;
        for (int i = 0; i < marks.length; i++) {
            if(marks[i]>=35)
            {
                Passedcount++;
            }
        }
        return Passedcount;
    }
    public static void main(String[] args) {
        int marks[] = {40,22,35,90,18};
        int pass = getPassedStudent(marks);
        System.out.println(pass);
    }
}
