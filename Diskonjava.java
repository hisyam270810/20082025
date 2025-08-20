
import java.util.Scanner;

public class DiskonSecond {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan harga pembelian:");
        double pembelian = input.nextDouble();

        if (pembelian > 1000000) {
            System.out.println("Anda mendapatkan diskon 25%");
            double diskon = pembelian * 0.25;
            pembelian -= diskon;
            System.out.println("Total harga setelah diskon: " + pembelian);
            
        }
        else if (pembelian > 750000) {
            System.out.println("Anda mendapatkan diskon 15%");
            double diskon = pembelian * 0.15;
            pembelian -= diskon;
            System.out.println("Total harga setelah diskon: " + pembelian);
        }
        else if (pembelian > 500000) {
            System.out.println("Anda mendapatkan diskon 10%");
            double diskon = pembelian * 0.10;
            pembelian -= diskon;
            System.out.println("Total harga setelah diskon: " + pembelian);
            
        }
        else {
            System.out.println("Tidak ada diskon");
            double diskon = 0;
            System.out.println("Total harga: " + pembelian);
        }

        System.out.println("Masukkan uang tunai:");
        double uang = input.nextDouble();
        double kembalian = uang - pembelian;

        if (kembalian < 0) {
            System.out.println("Uang tunai tidak cukup untuk membayar total harga.");
        } else {
            System.out.println("Uang kembalian: " + kembalian);
        }

        System.out.println("Terima kasih telah berbelanja!");
        input.close();
    }
}
