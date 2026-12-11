public class SecondLargest {
    void main() {
        int a = 15;
        int b = 42;
        int c = 27;

        // Check if a is the largest
        if (a > b && a > c) {

            // a is largest, so compare b and c
            if (b > c) {
                IO.println(b); // b is second largest
            } else {
                IO.println(c); // c is second largest
            }

        // Check if b is the largest
        } else if (b > a && b > c) {

            // b is largest, so compare a and c
            if (a > c) {
                IO.println(a); // a is second largest
            } else {
                IO.println(c); // c is second largest
            }

        // If neither a nor b is largest, c is largest
        } else {

            // c is largest, so compare a and b
            if (a > b) {
                IO.println(a); // a is second largest
            } else {
                IO.println(b); // b is second largest
            }
        }
    }
}