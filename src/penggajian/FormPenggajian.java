/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package penggajian;

import authentiocation.AuthenticationController;
import authentiocation.User;
import jabatan.Jabatan;
import jabatan.JabatanController;
import java.awt.HeadlessException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import karyawan.Karyawan;
import karyawan.KaryawanController;
import keterlamabatan.Keterlambatan;
import keterlamabatan.KeterlambatanController;
import lembur.Lembur;
import lembur.LemburController;
import utils.Utils;

/**
 *
 * @author admin
 */
public class FormPenggajian extends javax.swing.JFrame {
    private final JabatanController jabatanController = new JabatanController();
    private final KaryawanController karyawanController = new KaryawanController();
    private final PenggajianController penggajianController = new PenggajianController();
    private final KeterlambatanController keterlambatanController = new KeterlambatanController();
    private final AuthenticationController authenticationController = new AuthenticationController();
    private final LemburController lemburController = new LemburController();
    private final Utils utils = new Utils();
    private DefaultTableModel model;
    private class KalkulasiPenggajian {
        Karyawan karyawan;
        Jabatan jabatan;
        int totalJamKeterlambatan;
        int totalJamLembur;
        double totalLembur;
        double totalPotongan;
        double gajiBersih;
    }
    /**
     * Creates new form FormPenggajian
     */
    public FormPenggajian() {
        initComponents();
        initRowTabel();
    }
    
    private List<KalkulasiPenggajian> hitungKalkulasiPenggajian(Date date, String filterIdKaryawan) throws Exception {
        List<KalkulasiPenggajian> hasil = new ArrayList<>();

        if (date == null) {
            return hasil;
        }

        final List<Karyawan> daftarKaryawan = karyawanController.dataKaryawan(true);

        for (int i = 0; i < daftarKaryawan.size(); i++) {
            int totalJamKeterlambatan = 0;
            int totalJamLembur = 0;

            Karyawan karyawan = daftarKaryawan.get(i);

            if (filterIdKaryawan != null 
                    && !filterIdKaryawan.trim().isEmpty() 
                    && !String.valueOf(karyawan.id).equals(filterIdKaryawan.trim())) {
                continue;
            }

            Jabatan jabatan = jabatanController.detailJabatan(karyawan.idJabatan);

            List<Keterlambatan> dataKeterlambatan =
                    keterlambatanController.dataKeterlambatanSatuBulan(karyawan.id, date);

            List<Lembur> dataLembur =
                    lemburController.dataLemburSatuBulan(karyawan.id, date);

            for (Keterlambatan item : dataKeterlambatan) {
                totalJamKeterlambatan += item.jam;
            }

            for (Lembur item : dataLembur) {
                totalJamLembur += item.jam;
            }

            double gajiPerJam = jabatan.gajiPerJam();
            double totalPotongan = utils.formatDecimal(gajiPerJam * totalJamKeterlambatan);
            double totalLembur = utils.formatDecimal(gajiPerJam * totalJamLembur);
            double gajiBersih = jabatan.gajiPokok + jabatan.tunjangan + totalLembur - totalPotongan;

            KalkulasiPenggajian item = new KalkulasiPenggajian();
            item.karyawan = karyawan;
            item.jabatan = jabatan;
            item.totalJamKeterlambatan = totalJamKeterlambatan;
            item.totalJamLembur = totalJamLembur;
            item.totalLembur = totalLembur;
            item.totalPotongan = totalPotongan;
            item.gajiBersih = gajiBersih;

            hasil.add(item);
        }

        return hasil;
    }
    
    private void initColumnTabel() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tbl_gaji.setModel(model);
        tbl_gaji.setRowHeight(24);
        tbl_gaji.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        model.addColumn("No");
        model.addColumn("Nama");
        model.addColumn("Jabatan");
        model.addColumn("Lembur");
        model.addColumn("Potongan");
        model.addColumn("Gaji Bersih");
    }
    
    private void initColumnTabelPreviewKalkulasi() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tbl_gaji.setModel(model);

        // Karena kolom preview cukup banyak, aktifkan horizontal scroll
        tbl_gaji.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        model.addColumn("No");
        model.addColumn("ID Karyawan");
        model.addColumn("Nama");
        model.addColumn("Jabatan");
        model.addColumn("Gaji Pokok");
        model.addColumn("Tunjangan");
        model.addColumn("Gaji / Jam");
        model.addColumn("Jam Lembur");
        model.addColumn("Total Lembur");
        model.addColumn("Jam Terlambat");
        model.addColumn("Potongan");
        model.addColumn("Gaji Bersih");
    }
    
    private void initRowTabel() {
        initColumnTabel();

        model.getDataVector().removeAllElements();
        model.fireTableDataChanged();

        final Date date = cal_bulan.getDate();

        if (date == null) {
            JOptionPane.showMessageDialog(this, "Pilih bulan dan tahun terlebih dahulu!");
            return;
        }

        final long tanggalAwal = utils.dayStart(date);
        final long tanggalAkhir = utils.dayEnd(date);

        try {
            final List<Penggajian> daftarPenggajian =
                    penggajianController.dataPenggajian(tanggalAwal, tanggalAkhir);

            for (int i = 0; i < daftarPenggajian.size(); i++) {
                int no = i + 1;

                Penggajian penggajian = daftarPenggajian.get(i);
                Karyawan karyawan = karyawanController.detailKaryawan(penggajian.idKaryawan);
                Jabatan jabatan = jabatanController.detailJabatan(karyawan.idJabatan);

                Object[] obj = new Object[6];

                obj[0] = no;
                obj[1] = karyawan.nama;
                obj[2] = jabatan.namaJabatan;
                obj[3] = utils.formatToRupiah(penggajian.totalLembur);
                obj[4] = utils.formatToRupiah(penggajian.totalPotongan);
                obj[5] = utils.formatToRupiah(penggajian.gajiBersih);

                model.addRow(obj);
            }

        } catch (Exception ex) {
            System.out.println(ex);
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data penggajian: " + ex.getMessage());
        }
    }
    
    private void previewKalkulasiPenggajian() {
        initColumnTabelPreviewKalkulasi();

        model.getDataVector().removeAllElements();
        model.fireTableDataChanged();

        try {
            final Date date = cal_bulan.getDate();

            if (date == null) {
                JOptionPane.showMessageDialog(this, "Pilih bulan dan tahun terlebih dahulu!");
                return;
            }

            final List<Karyawan> daftarKaryawan = karyawanController.dataKaryawan(true);
            final String filterIdKaryawan = txt_id_karyawan.getText().trim();

            int no = 1;

            for (int i = 0; i < daftarKaryawan.size(); i++) {
                int totalJamKeterlambatan = 0;
                int totalJamLembur = 0;

                Karyawan karyawan = daftarKaryawan.get(i);

                // Jika ID Karyawan diisi, tampilkan hanya karyawan tersebut
                if (!filterIdKaryawan.isEmpty() && !String.valueOf(karyawan.id).equals(filterIdKaryawan)) {
                    continue;
                }

                Jabatan jabatan = jabatanController.detailJabatan(karyawan.idJabatan);

                List<Keterlambatan> dataKeterlambatan =
                        keterlambatanController.dataKeterlambatanSatuBulan(karyawan.id, date);

                List<Lembur> dataLembur =
                        lemburController.dataLemburSatuBulan(karyawan.id, date);

                if (!dataKeterlambatan.isEmpty()) {
                    for (Keterlambatan item : dataKeterlambatan) {
                        totalJamKeterlambatan += item.jam;
                    }
                }

                if (!dataLembur.isEmpty()) {
                    for (Lembur item : dataLembur) {
                        totalJamLembur += item.jam;
                    }
                }

                double gajiPerJam = jabatan.gajiPerJam();
                double totalPotongan = utils.formatDecimal(gajiPerJam * totalJamKeterlambatan);
                double totalLembur = utils.formatDecimal(gajiPerJam * totalJamLembur);
                double gajiBersih = jabatan.gajiPokok + jabatan.tunjangan + totalLembur - totalPotongan;

                Object[] obj = new Object[12];

                obj[0] = no++;
                obj[1] = karyawan.id;
                obj[2] = karyawan.nama;
                obj[3] = jabatan.namaJabatan;
                obj[4] = utils.formatToRupiah(jabatan.gajiPokok);
                obj[5] = utils.formatToRupiah(jabatan.tunjangan);
                obj[6] = utils.formatToRupiah(gajiPerJam);
                obj[7] = totalJamLembur;
                obj[8] = utils.formatToRupiah(totalLembur);
                obj[9] = totalJamKeterlambatan;
                obj[10] = utils.formatToRupiah(totalPotongan);
                obj[11] = utils.formatToRupiah(gajiBersih);

                model.addRow(obj);
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Data preview kalkulasi tidak ditemukan.");
            }

        } catch (Exception ex) {
            System.out.println(ex);
            JOptionPane.showMessageDialog(this, "Gagal menampilkan preview kalkulasi: " + ex.getMessage());
        }
    }
    
    private void tampilkanDialogPreviewKalkulasi() {
        try {
            final Date date = cal_bulan.getDate();

            if (date == null) {
                JOptionPane.showMessageDialog(this, "Pilih bulan dan tahun terlebih dahulu!");
                return;
            }

            final String filterIdKaryawan = txt_id_karyawan.getText().trim();

            List<KalkulasiPenggajian> daftarKalkulasi =
                    hitungKalkulasiPenggajian(date, filterIdKaryawan);

            if (daftarKalkulasi.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Data kalkulasi penggajian tidak ditemukan.");
                return;
            }

            String[] columns = {
                "No",
                "ID Karyawan",
                "Nama",
                "Jabatan",
                "Gaji Pokok",
                "Tunjangan",
                "Gaji / Jam",
                "Jam Lembur",
                "Total Lembur",
                "Jam Terlambat",
                "Potongan",
                "Gaji Bersih"
            };

            DefaultTableModel previewModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            int no = 1;
            double totalGajiBersih = 0;
            double totalLembur = 0;
            double totalPotongan = 0;

            for (KalkulasiPenggajian item : daftarKalkulasi) {
                Object[] row = new Object[12];

                row[0] = no++;
                row[1] = item.karyawan.id;
                row[2] = item.karyawan.nama;
                row[3] = item.jabatan.namaJabatan;
                row[4] = utils.formatToRupiah(item.jabatan.gajiPokok);
                row[5] = utils.formatToRupiah(item.jabatan.tunjangan);
                row[6] = utils.formatToRupiah(item.jabatan.gajiPerJam());
                row[7] = item.totalJamLembur;
                row[8] = utils.formatToRupiah(item.totalLembur);
                row[9] = item.totalJamKeterlambatan;
                row[10] = utils.formatToRupiah(item.totalPotongan);
                row[11] = utils.formatToRupiah(item.gajiBersih);

                previewModel.addRow(row);

                totalGajiBersih += item.gajiBersih;
                totalLembur += item.totalLembur;
                totalPotongan += item.totalPotongan;
            }

            JTable previewTable = new JTable(previewModel);
            previewTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            previewTable.setRowHeight(24);

            aturLebarKolomPreview(previewTable);

            JLabel lblSummary = new JLabel(
                    "Total Karyawan: " + daftarKalkulasi.size()
                    + "    |    Total Lembur: " + utils.formatToRupiah(totalLembur)
                    + "    |    Total Potongan: " + utils.formatToRupiah(totalPotongan)
                    + "    |    Total Gaji Bersih: " + utils.formatToRupiah(totalGajiBersih)
            );

            JButton btnTutup = new JButton("Tutup");

            JPanel panelAtas = new JPanel(new BorderLayout());
            panelAtas.add(new JLabel("Preview Kalkulasi Penggajian"), BorderLayout.NORTH);
            panelAtas.add(lblSummary, BorderLayout.SOUTH);

            JPanel panelBawah = new JPanel();
            panelBawah.add(btnTutup);

            JDialog dialog = new JDialog(this, "Preview Kalkulasi Penggajian", true);
            dialog.setLayout(new BorderLayout(10, 10));
            dialog.add(panelAtas, BorderLayout.NORTH);
            dialog.add(new JScrollPane(previewTable), BorderLayout.CENTER);
            dialog.add(panelBawah, BorderLayout.SOUTH);

            btnTutup.addActionListener(e -> dialog.dispose());

            dialog.setSize(new Dimension(1100, 500));
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);

        } catch (Exception ex) {
            System.out.println(ex);
            JOptionPane.showMessageDialog(this, "Gagal menampilkan preview kalkulasi: " + ex.getMessage());
        }
    }
    
    public void proses() {
        try {
            final Date date = cal_bulan.getDate();

            if (date == null) {
                JOptionPane.showMessageDialog(this, "Pilih bulan dan tahun terlebih dahulu!");
                return;
            }

            final User user = authenticationController.user;

            if (user == null) {
                JOptionPane.showMessageDialog(this, "User login tidak ditemukan!");
                return;
            }

            List<KalkulasiPenggajian> daftarKalkulasi =
                    hitungKalkulasiPenggajian(date, "");

            if (daftarKalkulasi.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tidak ada data karyawan untuk diproses!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Proses penggajian untuk " + daftarKalkulasi.size() + " karyawan?",
                    "Konfirmasi Proses Penggajian",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            List<Object[]> temp = new ArrayList<>();
            List<Object[]> tempLaporan = new ArrayList<>();

            for (KalkulasiPenggajian item : daftarKalkulasi) {
                Object[] obj = new Object[7];

                obj[0] = item.karyawan.id;
                obj[1] = user.id;
                obj[2] = item.totalLembur;
                obj[3] = item.totalPotongan;
                obj[4] = item.gajiBersih;
                obj[5] = utils.dayStart(date);
                obj[6] = utils.epochTimeNow();

                temp.add(obj);

                Object[] objLaporan = new Object[9];

                objLaporan[0] = item.karyawan.id;
                objLaporan[1] = item.karyawan.nama;
                objLaporan[2] = item.jabatan.namaJabatan;
                objLaporan[3] = item.jabatan.gajiPokok;
                objLaporan[4] = item.jabatan.tunjangan;
                objLaporan[5] = item.totalLembur;
                objLaporan[6] = item.totalPotongan;
                objLaporan[7] = item.gajiBersih;
                objLaporan[8] = utils.epochTimeNow();

                tempLaporan.add(objLaporan);
            }

            final boolean sukses = penggajianController.simpan(temp, tempLaporan, date);

            if (sukses) {
                JOptionPane.showMessageDialog(this, "Data penggajian berhasil diproses dan disimpan!");
                initRowTabel();
            } else {
                JOptionPane.showMessageDialog(this, "Data penggajian gagal disimpan!");
            }

        } catch (Exception ex) {
            System.out.println(ex);
            JOptionPane.showMessageDialog(this, "Gagal memproses penggajian: " + ex.getMessage());
        }
    }
    
    private void aturLebarKolomPreview(JTable table) {
        int[] widths = {
            50,   // No
            90,   // ID Karyawan
            180,  // Nama
            140,  // Jabatan
            120,  // Gaji Pokok
            120,  // Tunjangan
            120,  // Gaji / Jam
            90,   // Jam Lembur
            120,  // Total Lembur
            110,  // Jam Terlambat
            120,  // Potongan
            140   // Gaji Bersih
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cal_bulan = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btn_proses = new javax.swing.JButton();
        btn_laporan = new javax.swing.JButton();
        btn_preview_kalkulasi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_gaji = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        txt_id_karyawan = new javax.swing.JTextField();
        btn_cari = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        cal_bulan.setDate(java.util.Date.from(Instant.now())
        );
        cal_bulan.setDateFormatString("MMM, yyyy");

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("Form Penggajian");

        jLabel2.setText("Bulan dan Tahun");

        btn_proses.setText("Proses");
        btn_proses.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btn_prosesMousePressed(evt);
            }
        });
        btn_proses.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_prosesActionPerformed(evt);
            }
        });

        btn_laporan.setText("Laporan");
        btn_laporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_laporanActionPerformed(evt);
            }
        });

        btn_preview_kalkulasi.setText("Preview Kalkulasi Penggajian");
        btn_preview_kalkulasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_preview_kalkulasiActionPerformed(evt);
            }
        });

        tbl_gaji.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tbl_gaji);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel3.setText("Data Penggajian Tersimpan");

        btn_cari.setText("Cari");
        btn_cari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cariActionPerformed(evt);
            }
        });

        jLabel4.setText("ID Karyawan");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 529, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txt_id_karyawan)
                                        .addGap(3, 3, 3)
                                        .addComponent(btn_cari))
                                    .addComponent(cal_bulan, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_proses)
                                        .addGap(18, 18, 18)
                                        .addComponent(btn_preview_kalkulasi, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btn_laporan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(41, 41, 41)))))))
                .addGap(104, 104, 104))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jLabel1)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(cal_bulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_id_karyawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_cari)
                    .addComponent(jLabel4))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_proses)
                    .addComponent(btn_laporan)
                    .addComponent(btn_preview_kalkulasi))
                .addGap(63, 63, 63)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn_prosesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_prosesActionPerformed
        // TODO add your handling code here:
        proses();
    }//GEN-LAST:event_btn_prosesActionPerformed

    private void btn_laporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_laporanActionPerformed
        utils.bukaLaporan("laporan_penggajian", penggajianController.con);
    }//GEN-LAST:event_btn_laporanActionPerformed

    private void btn_prosesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_prosesMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_prosesMousePressed

    private void btn_preview_kalkulasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_preview_kalkulasiActionPerformed
        // TODO add your handling code here:
        tampilkanDialogPreviewKalkulasi();
    }//GEN-LAST:event_btn_preview_kalkulasiActionPerformed

    private void btn_cariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cariActionPerformed
        // TODO add your handling code here:
        initRowTabel();
    }//GEN-LAST:event_btn_cariActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormPenggajian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormPenggajian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormPenggajian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormPenggajian.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormPenggajian().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cari;
    private javax.swing.JButton btn_laporan;
    private javax.swing.JButton btn_preview_kalkulasi;
    private javax.swing.JButton btn_proses;
    private com.toedter.calendar.JDateChooser cal_bulan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbl_gaji;
    private javax.swing.JTextField txt_id_karyawan;
    // End of variables declaration//GEN-END:variables
}
