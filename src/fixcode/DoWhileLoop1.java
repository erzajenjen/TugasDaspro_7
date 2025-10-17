package fixcode;

public class DoWhileLoop1 {

    public int getOddNumbersAndSum(int max) {
        int i = 1;
        int sum = 0;

        if (max <= 0) {
            return 0;
        }

        do {
            if (i % 2 != 0) {
                sum += i;
            }
            i++;
        } while (i <= max);

        return sum;
    }
}
