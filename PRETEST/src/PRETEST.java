import java.util.Scanner;
public class PRETEST {
    public static void main(String[] args) throws Exception {
        System.out.println("Masukkan usia:");
        int usia = new Scanner (System.in).nextInt();
        if (usia >= 18){
        System.out.println("Masukkan berat badan: ");
        float berat = new Scanner (System.in).nextFloat();
        System.out.println("Masukkan kadar hemoglobin: ");
        float hemoglobin = new Scanner (System.in).nextFloat();

        
            if (hemoglobin >= 12.5){
                System.out.println("Anda lolos untuk mendonor.");
            } 
            
            else {
                System.out.println("Kadar hemoglobin anda terlalu rendah, anda tidak lolos mendonor.");
            }
        }
        
        else {
            System.out.println("Usia anda belum mencukupi, anda tidak lolos mendonor.");
        }
    }
}
