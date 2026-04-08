public class MainPenjualanTiket {
    public static void main(String[] args) {
        Tiket[] daftarTiket = new Tiket[3];

        daftarTiket[0] = new TiketEksekutif("G-101", "Jakarta - Surabaya", 500000, 3, 150000);
        daftarTiket[1] = new TiketBisnis("B-202", "Jakarta - Bandung", 250000, 2, 50000);
        daftarTiket[2] = new TiketEkonomi("E-303", "Jakarta - Semarang", 150000, 1);

        System.out.println("=== Informasi Tiket ===");
        for (Tiket t : daftarTiket) {
            t.tampilkanInfo();
            System.out.println("----------------------");
        }

        System.out.println("\n=== Demonstrasi Interface Diskon ===");
        for (Tiket t : daftarTiket) {
            if (t instanceof Diskon) {
                Diskon diskon = (Diskon) t;
                System.out.println("Tiket " + t.getNomorKereta() + " mendapatkan diskon: " + diskon.hitungDiskon());
                diskon.infoDiskon();
            }
        }
    }
}