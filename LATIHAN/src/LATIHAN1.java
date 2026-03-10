import java.util.Scanner;
public class LATIHAN1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        float pertama = sc.nextInt();
        System.out.print("Masukkan angka kedua: ");
        float kedua = sc.nextInt();
        System.out.print("Masukkan operator: ");
        String operator = sc.next();
        
        switch (operator){
            case "+":
            System.out.println("Hasil: " + pertama + kedua);
            break;

            case "-":
            System.out.println("Hasil: " + (pertama - kedua));
            break;

            case "*":
            System.out.println("Hasil: " + pertama * kedua);
            break;

            case "/":
                if (kedua != 0){
                    System.out.println("Hasil: " + pertama / kedua);
                } else {System.out.println("Error!");}
            break;
            
            default:
            System.out.println("Operator salah!");
        }
    }
}