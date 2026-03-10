package no2;

import java.util.Scanner;

public class No2 {

    // method untuk menghitung jumlah bilangan genap
    public static int jumlahGenap(int batasAwal, int batasAkhir) {
        int jumlah = 0;

        for (int i = batasAwal; i <= batasAkhir; i++) {
            if (i % 2 == 0) {
                jumlah += i;
            }
        }

        return jumlah;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        int hasil = jumlahGenap(batasAwal, batasAkhir);

        System.out.println("Jumlah deret bilangan genap = " + hasil);
    }
}