package org.example;// 🔹 Import Java API packages
import java.util.Random;   // ← Java API: java.util.Random digunakan untuk menghasilkan nilai acak
import java.util.Scanner;  // ← Java API: java.util.Scanner digunakan untuk input dari user

public class codelab2 {
    public static void main(String[] args) {

        // 🔹 Membuat objek dari class API bawaan Java
        Scanner input = new Scanner(System.in);  // ← Java API dari java.util
        Random random = new Random();            // ← Java API dari java.util

        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Menghasilkan Bilangan Bulat Acak");
            System.out.println("2. Mengambil Karakter Acak dari String");
            System.out.println("3. Keluar");
            System.out.print("Pilihan: ");

            // 🔹 Mengambil input angka dari user
            pilihan = input.nextInt();           // ← Java API: method nextInt() dari class Scanner
            input.nextLine();                    // ← Java API: method nextLine() dari class Scanner

            switch (pilihan) {
                case 1:
                    System.out.print("\nMasukkan nilai minimum: ");
                    int min = input.nextInt();    // ← Scanner API
                    System.out.print("Masukkan nilai maksimum: ");
                    int max = input.nextInt();    // ← Scanner API

                    // 🔹 Menghasilkan bilangan acak
                    int bilAcak = random.nextInt(max - min + 1) + min;
                    // ↑ Java API: nextInt() dari class Random menghasilkan integer acak
                    System.out.println("Bilangan bulat acak antara " + min + " dan " + max + ": " + bilAcak);
                    break;

                case 2:
                    System.out.print("\nMasukkan sebuah kata/kalimat: ");
                    String teks = input.nextLine();   // ← Scanner API

                    if (teks.isEmpty()) {             // ← String API (method bawaan java.lang.String)
                        System.out.println("String tidak boleh kosong!");
                    } else {
                        int indeks = random.nextInt(teks.length());  // ← Random API dan String API (length())
                        char karakter = teks.charAt(indeks);         // ← String API: ambil karakter di posisi tertentu
                        System.out.println("Karakter acak dari string: " + karakter);
                    }
                    break;

                case 3:
                    System.out.println("\nKeluar dari program.");
                    break;

                default:
                    System.out.println("\nPilihan tidak valid! Silakan pilih 1-3.");
            }

        } while (pilihan != 3);

        input.close();  // ← Scanner API: menutup resource input
    }
}