package base;

public class elektronik extends produk {
    private int masaGaransi;
    private String merk;
    private static final double PPn = 0.11;

    public elektronik (String nama, String merk, double harga, int stok, int masaGaransi) {
        super(nama, harga, stok);
        this.masaGaransi = masaGaransi;
    }

    public void tampilData(){
        super.tampilkanInfo();
        System.out.println("masa garansi : " + masaGaransi);
        System.out.println(" " );
    }

    public void setGaransi(int masaGaransi){
        this.masaGaransi = masaGaransi;
    }
    
    @Override
    public void tampilkanInfo (){
        super.tampilkanInfo();
        System.out.println("Masa garansi" + masaGaransi);
    }

    public double hitungPajak(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) * PPn;
    }

    public double hitungPajak(int jumlahBeli, double persenPajak){
        return hitungTotalHarga(jumlahBeli) * (persenPajak /100);
    }

    public double hitungHargaSetelahPajak(int jumlahBeli) {
        return hitungTotalHarga(jumlahBeli) + hitungPajak(jumlahBeli);
    }

}
