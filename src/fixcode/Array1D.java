package fixcode;

public class Array1D {

    // Method yang digunakan oleh test
    public String getArrayInfo(int[] numbers) {
        // Buat string dari isi array dan hitung jumlahnya
        StringBuilder sb = new StringBuilder();
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sb.append(numbers[i]);
            if (i < numbers.length - 1) sb.append(" ");
            sum += numbers[i];
        }

        return sb.toString() + "\nSum: " + sum;
    }
}
