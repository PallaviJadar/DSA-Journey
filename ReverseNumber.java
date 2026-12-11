public class ReverseNumber
{
    int revnum(int num)
    {
        int temp = num;
        int rev = 0;
        while(num > 0)
        {
            int dig = num % 10;
            //  shift the old rev one place left, then add the digit.
            rev = rev * 10 + dig; // Shift rev left, add digit
            num = num / 10;
        }
        return rev;
    }
            /*  5832 % 10 → 2
            rev = 0 * 10 + 2 → 2

            583 % 10 → 3
            rev = 2 * 10 + 3 → 23

            58 % 10 → 8
            rev = 23 * 10 + 8 → 238

            5 % 10 → 5
            rev = 238 * 10 + 5 → 2385
            */
    void main()
    {
        ReverseNumber r = new ReverseNumber();

        int rev = r.revnum(5832);

        IO.println(rev);
    }
}