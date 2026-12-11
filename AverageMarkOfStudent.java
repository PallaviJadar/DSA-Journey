public class AverageMarkOfStudent {
    public static double getAverageOfMarks(int marks[])
    {
        if(marks == null || marks.length==0)
            return 0;
        double sum = 0; 
        double totalSubjects = marks.length;
        for(int i = 0; i<marks.length;i++)
        {
            sum = sum+marks[i];
        }
        double average = sum/totalSubjects;
        return average;
    }
    public static void main(String[] args) {
        int marks[] ={70,85,90};
        
        double avg = getAverageOfMarks(marks);
        System.out.println(avg);

    }
}
