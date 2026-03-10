package no1;

import java.util.Scanner;

public class No1 {

    // method untuk mengulang teks
    public static void ulangTeks(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("Saya senang belajar bahasa Java");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah N: ");
        int n = input.nextInt();

        ulangTeks(n);
    }
}