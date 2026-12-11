public class PassedStudents {
    public static int getPassedStudents(int marks[])
    {
        int pass = 0;
        for(int i = 0 ; i< marks.length;i++)
        {
            if(marks[i]>=35)
                pass++;
            
        }
        return pass;
    }
    public static void main(String[] args) {
        int marks[] = {40 , 22,35,90,18};
        int res = getPassedStudents(marks);
        System.out.println(res);
    }
}
