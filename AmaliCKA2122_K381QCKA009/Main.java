public class Main {
    public static void main(String[] args) {

        Kereta kereta1 = new Kereta();
        kereta1.jenama = "Perodua";
        kereta1.warna = "Hitam";
        kereta1.tahun = 2022;

        Kereta kereta2 = new Kereta();
        kereta2.jenama = "Honda";
        kereta2.warna = "Putih";
        kereta2.tahun = 2024;

        System.out.println("Maklumat Kereta 1");
        kereta1.paparInfo();

        System.out.println();

        System.out.println("Maklumat Kereta 2");
        kereta2.paparInfo();
    }
}
