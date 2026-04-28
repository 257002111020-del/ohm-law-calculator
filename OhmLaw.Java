import java.util.Scanner;

public class OhmLaw {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;
        double V, I, R;

        System.out.println("=== Program Hukum Ohm ===");
        System.out.println("1. Hitung Tegangan");
        System.out.println("2. Hitung Arus");
        System.out.println("3. Hitung Hambatan");
        System.out.print("Pilih menu: ");
        pilih = input.nextInt();

        switch(pilih) {
            case 1:
                System.out.print("Masukkan Arus: ");
                I = input.nextDouble();
                System.out.print("Masukkan Hambatan: ");
                R = input.nextDouble();
                V = I * R;
                System.out.println("Tegangan = " + V + " Volt");
                break;
            case 2:
                System.out.print("Masukkan Tegangan: ");V = input.nextDouble();
                System.out.print("Masukkan Hambatan: ");
                R = input.nextDouble();
                I = V / R;
                System.out.println("Arus = " + I + " Ampere");
                break;
            case 3:
                System.out.print("Masukkan Tegangan: ");
                V = input.nextDouble();
                System.out.print("Masukkan Arus: ");
                I = input.nextDouble();
                R = V / I;
                System.out.println("Hambatan = " + R + " Ohm");
                break;
            default:
                System.out.println("Pilihan tidak tersedia");
        }
        input.close();
    }
}