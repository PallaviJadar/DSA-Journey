public class Calculator {

    int Sum(int a, int b )
    {
        int sum;
        return sum = a+b;
    }
    void main() {

        int a =10; int b =20;
        Calculator cal = new Calculator();
        int sum = cal.Sum(a, b);
        IO.println(sum);

    }
}
