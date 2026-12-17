package model;

public class ItemBelanja {
    private String namaItem;
    private double harga;
    private int qty;

    public ItemBelanja(String namaItem, double harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }

    public String getNamaItem() { return namaItem; }
    public double getHarga()    { return harga; }
    public int getQty()         { return qty; }

    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public void setHarga(double harga)       { this.harga = harga; }
    public void setQty(int qty)              { this.qty = qty; }

    // Subtotal = harga x qty
    public double getSubtotal() {
        return harga * qty;
    }
}
