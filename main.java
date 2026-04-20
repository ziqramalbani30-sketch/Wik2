import base.produk;

public class main {
    public static void main(String[] args) {
        produk p = new produk ("Indomie Goreng",3500,100);


        System.out.println(" harga : " + p.getHarga());
        System.out.println(" stok  : " + p.getStok());
        System.out.println(" nama  : " + p.getNama());
        
        p.setHarga(10000);
        System.out.println("harga setelah diubah : " + p.getHarga());

        p.setStok(150);
        System.out.println("stok setelah diubah  : " + p.getStok());
    }
}