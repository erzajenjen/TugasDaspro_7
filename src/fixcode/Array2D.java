package fixcode;

public class Array2D {

    public String getMatrixInfo(int[][] matrix) {
        StringBuilder sb = new StringBuilder();
        int total = 0;
        int count = 0;

        for (int i = 0; i < matrix.length; i++) {
            sb.append("Row ").append(i + 1).append(": ");
            for (int j = 0; j < matrix[i].length; j++) {
                int val = matrix[i][j];
                total += val;
                count++;

                // Tambahkan "E" jika genap, "O" jika ganjil
                if (val % 2 == 0) {
                    sb.append(val).append("E ");
                } else {
                    sb.append(val).append("O ");
                }
            }
            sb.append("\n");
        }

        double average = (double) total / count;
        sb.append("Total: ").append(total).append("\n");
        sb.append("Average: ").append(average);

        return sb.toString();
    }
}
