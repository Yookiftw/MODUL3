import java.util.Scanner;
public class POST_TEST {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        int saldo = 5000000;

        do {
            System.out.print("\n<<<<<<<<< M E N U >>>>>>>>>>\n 1. Cek saldo\n 2. Setor tunai\n 3. Tarik tunai\n 4. Keluar\nMasukkan pilihan: ");
            int pilihan = sc.nextInt();
            if (pilihan == 4){
                System.out.println("Terima kasih telah menggunakan layanan kami.");
                break;
            }
            switch (pilihan){
                case 1:
                    System.out.println("Saldo: " + saldo);
                    break;
                case 2:
                    System.out.print("Masukkan jumlah setor tunai: ");
                    int setor = sc.nextInt();
                    saldo += setor;
                    System.out.println("Setor tunai berhasil, saldo anda sekarang: " + saldo);
                    break;
                case 3:
                    System.out.print("Masukkan jumlah tarik tunai: ");
                    int tarik = sc.nextInt();
                    if (tarik <= saldo){
                        saldo -= tarik;
                        System.out.println("Tarik tunai berhasil, saldo anda sekarang: " + saldo);
                    } 
                    else if (saldo - tarik < 50000){
                        System.out.println("Tarik tunai gagal, saldo minimum harus mencapai Rp 50.000");
                    } else {
                        System.out.println("Tarik tunai gagal, saldo anda tidak mencukupi.");
                    }
                    break;
                case 4:
                    
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        while (true);
    }
}