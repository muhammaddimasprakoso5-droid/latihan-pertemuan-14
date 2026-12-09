import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            Connection conn = KoneksiDB.getConnection();
            System.out.println("=== INPUT DATA BARANG ===");
            String idBarang = "BRG001", namaBarang = "Aqua 600ml";
            double harga = 3000;
            int stok = 50;
            Barang barang = new Barang(idBarang, namaBarang, harga, stok);
            System.out.println("ID Barang   : " + idBarang);
            System.out.println("Nama Barang : " + namaBarang);
            System.out.println("Harga       : " + harga);
            System.out.println("Stok        : " + stok);
            System.out.println("Data barang berhasil disimpan!");

            System.out.println("\n=== TRANSAKSI PENJUALAN ===");
            System.out.print("Kode Member (kosong jika non-member): ");
            String member = input.nextLine();
            System.out.print("Pilih Paket Bundling? (Y/T): ");
            String bundling = input.nextLine();

            double total = harga;
            if (bundling.equalsIgnoreCase("Y")) {
                System.out.println("1. Hemat Sehat (Aqua + Roti) - Rp 8.000");
                if (input.nextLine().equals("1")) total = 8000;
            }
            double diskon = member.isEmpty() ? 0 : total * 0.10;
            double bayar = total - diskon;
            System.out.println("Total Belanja : Rp " + total);
            System.out.println("Diskon Member : Rp " + diskon);
            System.out.println("Total Bayar   : Rp " + bayar);

            System.out.print("Metode Bayar (Tunai/Transfer): ");
            String metode = input.nextLine();
            System.out.println("Metode Bayar  : " + metode);

            InterfaceTransaksi transaksi = member.isEmpty()
                    ? new PenjualanReguler() : new PenjualanMember();
            transaksi.prosesTransaksi();

            System.out.println("\n=== STRUK TRANSAKSI ===");
            System.out.println("No. Transaksi : TRS001");
            System.out.println("Tanggal       : " + java.time.LocalDateTime.now());
            System.out.println("Item          : Aqua 600ml x 1");
            System.out.println("Total         : Rp " + total);
            System.out.println("Diskon        : Rp " + diskon);
            System.out.println("Bayar         : Rp " + bayar);
            System.out.println("Terima Kasih!");
        } catch (Exception e) {
            System.out.println("Transaksi gagal: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
