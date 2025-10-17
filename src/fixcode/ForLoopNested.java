package fixcode;

public class ForLoopNested {

    public String getGrid(int codeInput) {
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= codeInput; i++) {
            for (int j = 1; j <= codeInput; j++) {
                sb.append("Row ").append(i).append(" Col ").append(j);
                // Tambahkan newline jika belum di baris terakhir
                if (!(i == codeInput && j == codeInput)) {
                    sb.append("\n");
                }
            }
        }

        return sb.toString();
    }
}
