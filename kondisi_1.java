public class kondisi_1 {
    public static void main(String[] args) {

        int usia = 16;
        double totlBelanja = 15000;

        if (usia < 18) {
            System.out.println("Akeses dibatasi: Di bawah 18 tahun.");
        } else if (totlBelanja >= 150000) {
            System.out.println("Akses diberikan + Diskon 15%");
        } else {
            System.out.println("Akses diberikan tanpa diskon.");
        }
}}