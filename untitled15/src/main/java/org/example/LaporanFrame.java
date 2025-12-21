package org.example;

import javax.swing.*;

public class LaporanFrame extends JFrame {

    public LaporanFrame() {
        setTitle("Laporan Hutang");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl1 = new JLabel("Total BELUM LUNAS:");
        JLabel lbl2 = new JLabel("Rp " + HutangManager.totalBelumLunas());
        JLabel lbl3 = new JLabel("Jumlah LUNAS: " + HutangManager.countStatus("LUNAS"));

        lbl1.setBounds(20, 30, 250, 25);
        lbl2.setBounds(20, 60, 250, 25);
        lbl3.setBounds(20, 90, 250, 25);

        add(lbl1); add(lbl2); add(lbl3);
    }
}
