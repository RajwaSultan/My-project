import java.util.ArrayList;
import java.util.Scanner;

public class filkommart {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("============ WELCOME TO FILKOMMART ============");
        System.out.print("Masukkan Nama Kasir: ");
        String kasir = sc.nextLine();

        System.out.print("Masukkan jumlah barang yang dibeli: ");
        int n = sc.nextInt();

        ArrayList<Barang> daftarBarang = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            System.out.println("\nBarang ke-" + i);
            System.out.print("Nama Barang   : ");
            String nama = sc.next();
            System.out.print("Jumlah Satuan : ");
            int jumlah = sc.nextInt();
            System.out.print("Harga Satuan  : ");
            int harga = sc.nextInt();

            daftarBarang.add(new Barang(nama, jumlah, harga));
        }

        System.out.println("\n=============== STRUK BELANJA ===============");
        System.out.println("Kasir : " + kasir);
        System.out.println("---------------------------------------------");

        int totalBelanja = 0;

        
        for(Barang b : daftarBarang){
            System.out.printf("%-10s %3d x Rp%-8d = Rp%d\n",
                    b.getNama(), b.getJumlah(), b.getHarga(), b.getTotalHarga());
            totalBelanja += b.getTotalHarga();
        }

        System.out.println("---------------------------------------------");
        System.out.printf("Total Belanja: Rp %d\n", totalBelanja);
        System.out.println("=============================================");
        System.out.println("     Terima Kasih Telah Berbelanja!");
        System.out.println("=============================================");

        sc.close();
    }
}

class Barang {

    private String nama;
    private int jumlah;
    private int harga;

    public Barang(String nama, int jumlah, int harga) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getHarga() {
        return harga;
    }

    public int getTotalHarga() {
        return jumlah * harga;
    }
}
