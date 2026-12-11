public class HotterDays {
    public static int getHotDaysOfWeek(int temp[])
    {
        if(temp == null || temp.length == 0)
            return 0;
        {

        }
        int countHot = 0;
        for(int i = 1; i<temp.length;i++)
        {
            if(temp[i]>temp[i-1])
            {
                countHot++;
            }
        }
        return countHot;
    }
    public static void main(String[] args) {
        int temp[] ={30, 32, 31, 35, 36, 34, 37};
        int count = getHotDaysOfWeek(temp);
        System.out.println(count);
    }
}
