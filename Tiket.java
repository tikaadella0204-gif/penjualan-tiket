public abstract class Tiket {
    private String nomorKereta;
    private String tujuan;
    private double hargaDasar;
    private int jumlahPenumpang;

    public Tiket(String nomorKereta, String tujuan, double hargaDasar, int jumlahPenumpang) {
        this.nomorKereta = nomorKereta;
        this.tujuan = tujuan;
        this.hargaDasar = hargaDasar;
        this.jumlahPenumpang = jumlahPenumpang;
    }

    public String getNomorKereta() { return nomorKereta; }
    public void setNomorKereta(String nomorKereta) { this.nomorKereta = nomorKereta; }
    public String getTujuan() { return tujuan; }
    public void setTujuan(String tujuan) { this.tujuan = tujuan; }
    public double getHargaDasar() { return hargaDasar; }
    public void setHargaDasar(double hargaDasar) { this.hargaDasar = hargaDasar; }
    public int getJumlahPenumpang() { return jumlahPenumpang; }
    public void setJumlahPenumpang(int jumlahPenumpang) { this.jumlahPenumpang = jumlahPenumpang; }

    public abstract double hitungHargaTotal();

    public void tampilkanInfo() {
        System.out.println("Nomor Kereta: " + nomorKereta);
        System.out.println("Tujuan: " + tujuan);
        System.out.println("Harga Dasar per Penumpang: " + hargaDasar);
        System.out.println("Jumlah Penumpang: " + jumlahPenumpang);
    }
}