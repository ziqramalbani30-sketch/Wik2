package base;

public class produk {
    
    //Atribut
    private String nama;
    String kategori;
    protected double harga;
    public int stok;

    //Constructor
    public produk(String nama, double harga, int stok, String kategori){
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.kategori = kategori;
    }

    public void tampilkanInfo(){
        System.out.println("Produk \t\t: " + nama);
        System.out.println("Kategori \t: " + kategori);
        System.out.println("Harga \t\t:" + harga);
        System.out.println("Stok \t\t: " + stok);
        System.out.println("--------");
    }
}