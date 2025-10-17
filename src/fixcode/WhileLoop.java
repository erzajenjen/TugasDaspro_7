package fixcode;

public class WhileLoop {

    public int getEvenNumbersAndSum(int max) {
        int i = 1;
        int sum = 0;

        while (i <= max) {
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        }

        return sum;
    }
}
