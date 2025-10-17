package fixcode;

public class WhileLoopNested {

    public String getTriangle(int max) {
        String result = "";
        int i = 1; // baris luar

        while (i <= max) {
            int j = 1; // bintang di setiap baris
            while (j <= i) {
                result += "*";
                j++;
            }

            // Tambah newline jika bukan baris terakhir
            if (i < max) {
                result += "\n";
            }

            i++;
        }

        return result;
    }
}
