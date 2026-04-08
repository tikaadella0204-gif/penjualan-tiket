public class TiketBisnis extends Tiket {
    private double biayaAkomodasi;

    public TiketBisnis(String nomorKereta, String tujuan, double hargaDasar, int jumlahPenumpang, double biayaAkomodasi) {
        super(nomorKereta, tujuan, hargaDasar, jumlahPenumpang);
        this.biayaAkomodasi = biayaAkomodasi;
    }

    @Override
    public double hitungHargaTotal() {
        return (getHargaDasar() + biayaAkomodasi) * getJumlahPenumpang();
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Biaya Akomodasi: " + biayaAkomodasi);
        System.out.println("Total Harga: " + hitungHargaTotal());
    }
}