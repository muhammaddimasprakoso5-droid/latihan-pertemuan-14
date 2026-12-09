public class PenjualanMember implements InterfaceTransaksi {
    @Override
    public void prosesTransaksi() {
        System.out.println("=== PENJUALAN MEMBER ===");
        System.out.println("Proses penjualan dengan diskon");
    }
}
