import java.util.Scanner;
public class LATIHAN2 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int pin = 7777;
        int i = 0;
        while (i <= 3){
            System.out.print("Masukkan PIN: ");
            int inPin = sc.nextInt();
            if (inPin == pin){
                System.out.println("PIN BENAR.");
                break;
            } else {
                System.out.println("PIN SALAH!");
                i++;
            if (i == 3){
                    System.out.println("AKUN TERKUNCI!");
                    break;
                }
            }

        }
    }
}    