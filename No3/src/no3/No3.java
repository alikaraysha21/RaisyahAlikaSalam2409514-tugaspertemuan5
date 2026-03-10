package no3;

import java.util.Scanner;

public class No3 {

    // method untuk menghitung PBB
    public static int hitungPBB(int a, int b) {

        while (b != 0) {
            int sisa = a % b;
            a = b;
            b = sisa;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int b = input.nextInt();

        int hasil = hitungPBB(a, b);

        System.out.println("PBB dari kedua bilangan = " + hasil);
    }
}