// Tugas Bu Aulia
import java.util.Scanner;

public class BelanjaBarangRaditya {
    public static void main(String[] args) {
        System.out.println("Masukkan Nama Barang 1: ");
        String namaBarang = new Scanner(System.in).nextLine();

        System.out.println("Masukkan Harga Barang 1: ");
        double hargaBarang = new Scanner(System.in).nextDouble();

        System.out.println("Masukkan Nama Barang 2: ");
        String namaBarang2 = new Scanner(System.in).nextLine();

        System.out.println("Masukkan Harga Barang 2: ");
        double hargaBarang2 = new Scanner(System.in).nextDouble();

        
        final int barLength = 30; 
        for (int i = 0; i <= 100; i++) {
            int filledLength = i * barLength / 100;
            String bar = "\033[32m" + repeatChar('█', filledLength) + "\033[0m" + repeatChar(' ', barLength - filledLength);
            System.out.print("\rLoading: [" + bar + "] " + i + "%");
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(); 
        System.out.print("=========================================================");
        System.out.print("\n\nBarang yang Anda beli: " + namaBarang);
        System.out.print("\nHarga Barang: Rp" + hargaBarang);
        System.out.print("\n\nBarang yang Anda beli: " + namaBarang2);
        System.out.print("\nHarga Barang: Rp" + hargaBarang2);
        System.out.print("\n\nTotal Harga: Rp" + (hargaBarang + hargaBarang2));
        System.out.print("\n\n=========================================================");
        
        
    }


    private static String repeatChar(char c, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}
