import java.util.Scanner;

public class belanja_buah {
    public static void main(String[] args) {
        System.out.println("Selamat datang di Toko Buah");
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah durian yang ingin dibeli: ");
        int durian = input.nextInt();
        System.out.println("Masukkan jumlah mangga yang ingin dibeli: ");
        int magga = input.nextInt();
        double hargadurian=15000,hargamagga=4500;
        double TotalHarga,uang,Kembali;

        TotalHarga=(durian * hargadurian + magga * hargamagga);
        System.out.println("jumlah durian yang dibeli: " + durian+"jumlah mangga yang dibeli: " + magga);
        System.out.println("Total Harga: " + TotalHarga);
        
        System.out.println("Masukkan Uang Tunai: ");
        uang = input.nextDouble();
        {
            Kembali = uang - TotalHarga;
            System.out.println("Uang Kembali: " + Kembali);
        }
        
        System.out.println("Terima kasih telah berbelanja di Toko Buah kami!");
    }
    
}
