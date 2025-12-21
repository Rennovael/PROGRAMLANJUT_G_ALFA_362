package org.example;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class HutangManager {
    public static ArrayList<Hutang> data = new ArrayList<>();
    private static final String FILE = "hutang.csv";

    public static void load() {
        data.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] s = line.split(",");
                data.add(new Hutang(
                        s[0],
                        Integer.parseInt(s[1]),
                        s[2],
                        LocalDate.parse(s[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("File belum ada.");
        }
    }

    public static void save() {
        try (FileWriter fw = new FileWriter(FILE)) {
            for (Hutang h : data) {
                fw.write(h.getNamaTeman() + "," + h.getJumlah() + "," +
                        h.getStatus() + "," + h.getTanggal() + "\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Comparator (WAJIB UAP)
    public static void sortByJumlah() {
        data.sort(Comparator.comparingInt(Hutang::getJumlah));
    }

    public static long countStatus(String status) {
        return data.stream().filter(h -> h.getStatus().equals(status)).count();
    }

    public static int totalBelumLunas() {
        return data.stream()
                .filter(h -> h.getStatus().equals("BELUM"))
                .mapToInt(Hutang::getJumlah)
                .sum();
    }
}
