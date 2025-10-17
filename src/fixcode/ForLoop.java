package fixcode;

public class ForLoop {

    public int getNumbersAndSum(int codeInput) {
        int sum = 0;

        // Implementasi pakai for loop
        for (int i = 1; i <= codeInput; i++) {
            sum += i;
        }

        return sum;
    }
}
