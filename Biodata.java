import java.util.Scanner;

public class Biodata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Header yang menarik
        System.out.println("====================================");
        System.out.println("        PROGRAM BIODATA DIRI         ");
        System.out.println("====================================");
        System.out.println();
        
        // Meminta input dari user
        System.out.print("Masukkan Nama Lengkap Anda     : ");
        String namaLengkap = input.nextLine();
        
        System.out.print("Masukkan Sekolah Asal Anda     : ");
        String sekolahAsal = input.nextLine();
        
        System.out.print("Masukkan Alamat Rumah Anda     : ");
        String alamatRumah = input.nextLine();
        
        System.out.print("Masukkan Hobi Anda             : ");
        String hobi = input.nextLine();
        
        System.out.print("Masukkan Cita-cita Anda        : ");
        String citaCita = input.nextLine();
        
        System.out.print("Masukkan Usia Anda             : ");
        int usia = input.nextInt();
        
        // Membersihkan newline character
        input.nextLine();
        
        // Output yang menarik
        System.out.println("\n\n====================================");
        System.out.println("           BIODATA ANDA            ");
        System.out.println("====================================");
        
        // Animasi sederhana
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("\n\nNama Lengkap   : " + namaLengkap);
        System.out.println("Sekolah Asal   : " + sekolahAsal);
        System.out.println("Alamat Rumah   : " + alamatRumah);
        System.out.println("Hobi           : " + hobi);
        System.out.println("Cita-cita      : " + citaCita);
        System.out.println("Usia           : " + usia + " tahun");
        
        // Pesan penutup
        System.out.println("\n====================================");
        System.out.println(" Terima kasih telah menggunakan ");
        System.out.println("      Program Biodata Kami      ");
        System.out.println("====================================");
        
        input.close();
    }
}