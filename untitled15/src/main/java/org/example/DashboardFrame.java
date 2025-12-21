package org.example;

import javax.swing.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(300, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTotal = new JLabel("Total Hutang Belum Lunas:");
        JLabel lblJumlah = new JLabel("Rp " + HutangManager.totalBelumLunas());
        JLabel lblBelum = new JLabel("BELUM: " + HutangManager.countStatus("BELUM"));
        JLabel lblLunas = new JLabel("LUNAS: " + HutangManager.countStatus("LUNAS"));

        JButton btnList = new JButton("List Hutang");
        JButton btnLaporan = new JButton("Laporan");

        lblTotal.setBounds(20, 20, 250, 25);
        lblJumlah.setBounds(20, 50, 250, 25);
        lblBelum.setBounds(20, 80, 250, 25);
        lblLunas.setBounds(20, 110, 250, 25);

        btnList.setBounds(50, 150, 180, 30);
        btnLaporan.setBounds(50, 190, 180, 30);

        add(lblTotal); add(lblJumlah);
        add(lblBelum); add(lblLunas);
        add(btnList); add(btnLaporan);

        btnList.addActionListener(e -> new ListHutangFrame().setVisible(true));
        btnLaporan.addActionListener(e -> new LaporanFrame().setVisible(true));
    }
}
