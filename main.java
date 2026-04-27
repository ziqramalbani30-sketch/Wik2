import base.produk;
import base.elektronik;
import base.makanan;

public class main {
    public static void main(String[] args) {
        
        elektronik laptop = new elektronik ("laptop lenovo", "Lenovo", 5000000, 10, 2);
        elektronik hp = new elektronik ("Hp Oppo", "Oppo",  7000000, 20, 5);
        makanan indomie = new makanan ("Mie Soto", 3500, 1000, 2030, "Junk food");
        makanan roti = new makanan ("Roti'O", 12000, 100, 2030, "makanan ringan");

        System.out.println("===DAFTAR PRODUK===");
        laptop.tampilkanInfo();
        hp.tampilkanInfo();
        indomie.tampilkanInfo();
        roti.tampilkanInfo();

        System.out.println("\n===Rincian Pajak Elektronik===");

        double pajakLaptop = laptop.hitungPajak(1);
        double totalLaptop = laptop.hitungHargaSetelahPajak(1);
        System.out.println("Laptop x1 (PPn standar 11%)");
        System.out.println("subtotal : Rp" + laptop.hitungTotalHarga(1));
        System.out.println("pajak : Rp" + pajakLaptop);
        System.out.println("total : Rp" + totalLaptop);

        double pajakHpCustom = hp.hitungPajak(1,5);
        System.out.println("\nHp Oppo FindX (pajak custom 5%)");
        System.out.println("subtotal : Rp" + hp.hitungTotalHarga(1));
        System.out.println("pajak : Rp" + pajakHpCustom);
        System.out.println("total : Rp" + (hp.hitungTotalHarga(1) + pajakHpCustom));

        System.out.println("\n===Rincian Diskon Makanan===");
        System.out.println("Indomie x10 (diskon otomatis)");
        System.out.println("subtotal : Rp" + indomie.hitungTotalHarga(1));
        System.out.println("diskon : Rp" + indomie.hitungDiskon(1));
        System.out.println("total : Rp" + (indomie.hitungHargaSetelahDiskon(1)));

        System.out.println("\nroti x5 (diskon custom 15%)");
        System.out.println("subtotal : Rp " + roti.hitungTotalHarga(5));
        System.out.println("diskon : Rp " + roti.hitungDiskon(5, 15));
        System.out.println("total : Rp " + (roti.hitungTotalHarga(5) - roti.hitungDiskon(5, 15)));

        System.out.println("\n ===Transaksi===");
        laptop.beli(1);
        hp.beli(1);
        indomie.beli(1);
        roti.beli(5);

    }
    
}