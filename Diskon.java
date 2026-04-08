public interface Diskon {
    double hitungDiskon();
    default void infoDiskon() {
        System.out.println("Diskon diterapkan.");
    }
}