package org.example;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Meminta input kalimat
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = scanner.nextLine();

        System.out.println("---");

        // 2. Mengambil kata kedua
        String[] kataKata = kalimat.split(" ");
        String kataKedua = "";
        if (kataKata.length >= 2) {
            kataKedua = kataKata[1];
        }
        System.out.println("Kata kedua : " + kataKedua);

        // 3. Mengubah seluruh kalimat menjadi huruf kapital
        String hurufKapital = kalimat.toUpperCase();
        System.out.println("Huruf Kapital : " + hurufKapital);

        // 4. Mengecek apakah kalimat mengandung kata "java"
        boolean mengandungJava = kalimat.toLowerCase().contains("java");
        System.out.println("Apakah mengandung kata 'java'? : " + mengandungJava);

        // 5. Menambahkan kata/kalimat baru di akhir
        System.out.print("Masukkan kata/kalimat untuk ditambah di akhir: ");
        String tambahan = scanner.nextLine();
        String setelahTambah = kalimat + " " + tambahan;
        System.out.println("Setelah menambah kata/kalimat : " + setelahTambah);

        // 6. Membalik kalimat yang sudah diubah (kita gunakan kalimat awal)
        String kalimatTerbalik = new StringBuilder(kalimat).reverse().toString();
        System.out.println("Kalimat terbalik: " + kalimatTerbalik);

        scanner.close();
    }
}