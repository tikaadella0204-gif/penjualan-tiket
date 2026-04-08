public class TiketEkonomi extends Tiket {
    public TiketEkonomi(String nomorKereta, String tujuan, double hargaDasar, int jumlahPenumpang) {
        super(nomorKereta, tujuan, hargaDasar, jumlahPenumpang);
    }

    @Override
    public double hitungHargaTotal() {
        return getHargaDasar() * getJumlahPenumpang();
    }
}