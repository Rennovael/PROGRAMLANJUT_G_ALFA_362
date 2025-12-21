package org.example;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class ListHutangFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    public ListHutangFrame() {
        setTitle("List Hutang Teman");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Nama", "Jumlah", "Status", "Tanggal"}, 0
        );
        table = new JTable(model);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        refreshTable();

        // ===== SEARCH =====
        JTextField tfSearch = new JTextField(15);

        tfSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                search();
            }

            private void search() {
                String text = tfSearch.getText();
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter(text, 0));
                }
            }
        });

        // ===== BUTTON =====
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnSort = new JButton("Sort Jumlah");

        btnTambah.addActionListener(e -> {
            new FormHutangDialog(this, null).setVisible(true);
            refreshTable();
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                new FormHutangDialog(this, HutangManager.data.get(modelRow)).setVisible(true);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            }
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                HutangManager.data.remove(modelRow);
                HutangManager.save();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
            }
        });

        btnSort.addActionListener(e -> {
            HutangManager.sortByJumlah();
            refreshTable();
        });

        // ===== PANEL =====
        JPanel panelTop = new JPanel();
        panelTop.add(new JLabel("Cari Nama:"));
        panelTop.add(tfSearch);
        panelTop.add(btnSort);

        JPanel panelBottom = new JPanel();
        panelBottom.add(btnTambah);
        panelBottom.add(btnEdit);
        panelBottom.add(btnHapus);

        add(panelTop, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Hutang h : HutangManager.data) {
            model.addRow(new Object[]{
                    h.getNamaTeman(),
                    h.getJumlah(),
                    h.getStatus(),
                    h.getTanggal()
            });
        }
    }
}
