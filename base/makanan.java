package base;

public class makanan extends produk {
    private int expired;
    private String kategori;

    public makanan (String nama, double harga, int stok, int expired, String kategori) {
        super(nama, harga, stok);
        this.expired = expired;
        this.kategori = kategori;
    }

    public void tampilData(){
        super.tampilkanInfo();
        System.out.println("expired : " + expired);
    }

    public void setExpired(int expired){
        this.expired = expired;
    }

    public String getKategori(){
        return kategori;
    }

    @Override
    public void tampilkanInfo(){
        System.out.println("[makanan]");
        super.tampilkanInfo();
        System.out.println("expired : " + expired);
        System.out.println("kategori : " + kategori);
    }

    //overloading
    //versi 1 - diskon otomatis jika beli >= 10
    public double hitungDiskon(int jumlahBeli){
        if (jumlahBeli >= 10) return hitungTotalHarga(jumlahBeli) * 0.05;
        return 0;
    }

    //versi 2 - diskon dengan persentase custom
    public double hitungDiskon(int jumlahBeli, double persenDiskon){
        return hitungTotalHarga(jumlahBeli) * (persenDiskon/100);
    }

    public double hitungHargaSetelahDiskon(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) - hitungDiskon(jumlahBeli);
    }
}

