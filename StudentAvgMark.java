public class StudentAvgMark {
    public static double getStudentAvgMark(int marks[])
    {
        int sum=0;
        double avg = 0;
        for(int i = 0; i<marks.length ; i++)
        {
            sum=sum+marks[i];
        }
        avg = sum/marks.length;
        return avg;
    }
    public static void main(String[] args) {
        int marks[] = {70,85,90,55};
        double res = getStudentAvgMark(marks);
        System.out.println(res);

    }
}
