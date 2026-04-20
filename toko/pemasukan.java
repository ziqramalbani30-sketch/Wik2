package toko;

import base.produk; //import class produk dari package elektronik

//package: elektronik (berbeda) - subclass dari produk 
class pemasukan extends produk {
    //
    private double totalPemasukan;

    public pemasukan (String nama, double harga, int stok, String kategori) {
        super(nama, harga, stok, kategori);
        this.totalPemasukan = 0;
    }

    void tambahPemasukan (int jumlah) {
        if (jumlah <= stok) {
            totalPemasukan += jumlah * harga ; //protected - boleh, karena pemasukan
            stok -= jumlah; //public - boleh
        } else {
            System.out.println("Stok tidak cukup!");
        }
    }
}
