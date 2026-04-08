public class TiketEksekutif extends Tiket implements Diskon {
    private double fasilitasTambahan; // misal: lounge, makan

    public TiketEksekutif(String nomorKereta, String tujuan, double hargaDasar, int jumlahPenumpang, double fasilitasTambahan) {
        super(nomorKereta, tujuan, hargaDasar, jumlahPenumpang);
        this.fasilitasTambahan = fasilitasTambahan;
    }

    @Override
    public double hitungHargaTotal() {
        double total = (getHargaDasar() + fasilitasTambahan) * getJumlahPenumpang();
        return total - hitungDiskon(); // setelah dikurangi diskon
    }

    @Override
    public double hitungDiskon() {
        // Diskon 10% jika jumlah penumpang > 2
        if (getJumlahPenumpang() > 2) {
            return 0.10 * hitungHargaTotalSebelumDiskon();
        }
        return 0;
    }

    private double hitungHargaTotalSebelumDiskon() {
        return (getHargaDasar() + fasilitasTambahan) * getJumlahPenumpang();
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Fasilitas Tambahan: " + fasilitasTambahan);
        System.out.println("Diskon: " + hitungDiskon());
        System.out.println("Total Harga: " + hitungHargaTotal());
    }
}