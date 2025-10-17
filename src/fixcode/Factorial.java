package fixcode;

public class Factorial {

    public int factorial(int n) {
        int result = 1;
        int i = 1;

        if (n == 0) {
            return 1;
        }

        do {
            result *= i;
            i++;
        } while (i <= n);

        return result;
    }
}
