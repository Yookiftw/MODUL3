import java.util.Scanner;
public class PRETEST {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan usia:");
        int usia = sc.nextInt();
        if (usia >= 18){
        System.out.println("Masukkan berat badan: "); //saya tidak memasukkan berat badan sebagai syarat karena relatif.
        float berat = sc.nextFloat();
        System.out.println("Masukkan kadar hemoglobin: ");
        float hemoglobin = sc.nextFloat();

        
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
