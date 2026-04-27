package base;

public class produk {
    
    //Atribut
    private String nama;
    private double harga;
    private int stok;

    //Constructor
    public produk(String nama, double harga, int stok){
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama(){
        return nama;
    }

    public double getHarga(){
        return harga;
    }

    public int getStok(){
        return stok;
    }

    public void setHarga(double harga){
        this.harga = harga;
    }

    public void setStok(int stok){
        this.stok = stok;
    }

    public double hitungTotalHarga (int jumlah) {
        return harga * jumlah ;
    }

    public void kuranginStok(int jumlah){
        if (jumlah > stok) {
            System.out.println("Stok tidak cukup!");
        }else {
            stok = stok - jumlah;
        }
    }

    public void beli(int jumlahBeli) {
        if (jumlahBeli <= 0) {
            System.out.println("Harus Beli Woy!");
        }
        if (jumlahBeli > stok) {
            System.out.println("stok" + nama + "tidak cukup! tersisa :" + stok);
            return;
        }
        stok -= jumlahBeli;

    }

    public void tampilkanInfo(){
        System.out.println("Produk \t: " + nama);
        System.out.println("Harga \t: Rp." + harga);
        System.out.println("Stok \t: " + stok);
        System.out.println("--------");
    }
}