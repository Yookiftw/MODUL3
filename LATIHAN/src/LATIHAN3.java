import java.util.Scanner;
public class LATIHAN3 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai akhir: ");
        int nilaiAkhir = sc.nextInt();
        System.out.print("Masukkan persentase presensi: ");
        int presensi = sc.nextInt();

        String status = (nilaiAkhir >= 75 && presensi >= 80)? "Lulus" : "Tidak lulus";
        System.out.println("Status: " + status);
    }
}