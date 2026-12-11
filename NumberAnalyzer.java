public class NumberAnalyzer
{
    int sum = 0;

    int NumAn(int num)
    {
        while(num > 0)
        {
            int digit = num % 10;

            // ❌ Mistake: this replaces the previous sum with the current digit.
            // sum = digit;

            // ✅ Correct: add the current digit to the previous sum.
            sum = sum + digit;

            num = num / 10;
        }

        return sum;
    }

    void main()
    {
        NumberAnalyzer n = new NumberAnalyzer();

        int result = n.NumAn(5832);

        IO.println(result);
    }
}