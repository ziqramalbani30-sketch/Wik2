import base.produk;
import base.elektronik;
import base.makanan;

public class main {
    public static void main(String[] args) {
        elektronik e = new elektronik ("mesin cuci", 1000000.0, 1, 1);
        e.setGaransi(12);
        e.tampilData();

        makanan m = new makanan ("Chicken",12000.0, 1945, 2070);
        m.setExpired(3000);
        m.tampilData();
    }
    
}