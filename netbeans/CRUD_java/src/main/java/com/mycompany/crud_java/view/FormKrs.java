/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.crud_java.view;

import com.mycompany.crud_java.controller.KrsController;
import com.mycompany.crud_java.controller.DosenController;
import com.mycompany.crud_java.controller.MahasiswaController;
import com.mycompany.crud_java.controller.MatakuliahController;
import com.mycompany.crud_java.model.dao.MahasiswaDAO;
import com.mycompany.crud_java.model.dao.MatakuliahDAO;
import com.mycompany.crud_java.model.dao.DosenDAO;
import com.mycompany.crud_java.model.dao.KrsDAO;
import com.mycompany.crud_java.model.entity.Krs;
import com.mycompany.crud_java.model.entity.Mahasiswa;
import com.mycompany.crud_java.model.entity.MataKuliah;
import com.mycompany.crud_java.model.entity.Dosen;
import java.util.List;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author karis
 */
public class FormKrs extends javax.swing.JPanel {
    private final KrsController controller = new KrsController();
    private final MahasiswaDAO mhsDAO = new MahasiswaDAO();
    private final DosenDAO dsnDAO = new DosenDAO();
    private final MatakuliahDAO mkDAO = new MatakuliahDAO();
    private final MahasiswaController mhsController = new MahasiswaController();
    private final DosenController dsnController = new DosenController();
    private final MatakuliahController mkController = new MatakuliahController();
    private DefaultTableModel tableModel;
    private int halamanAktif = 1;
    private final int LIMIT_PER_PAGE = 8;   

    /**
     * Creates new form FormKrs
     */
    public FormKrs() {
        initComponents();
        
        initTable();
        loadComboBoxMahasiswa();
        loadComboBoxMataKuliah();
        loadComboBoxDosen();  
        loadComboBoxSemester();
        
        tampilkanDataKrs();
        
        
    }
    
    
    public void loadComboBoxMahasiswa(){
        cbNamaMahasiswa.removeAllItems();
        List<Mahasiswa> list = mhsController.ReadMahasiswa();
        
        cbNamaMahasiswa.addItem("-- Pilih Nama Mahasiswa --");
        for (Mahasiswa mhs : list){
            cbNamaMahasiswa.addItem(mhs.getNama());
        }
    }
    
    public void loadComboBoxMataKuliah(){
        cbMataKuliah.removeAllItems();
        List<MataKuliah> list = mkController.ReadMataKuliah();
        
        cbMataKuliah.addItem("-- Pilih Mata Kuiah --");
        for(MataKuliah mk : list){
            cbMataKuliah.addItem(mk.getNamaMk());
        }
    }
    
    public void loadComboBoxDosen(){
        cbDosen.removeAllItems();
        List<Dosen> list = dsnController.readDosen();
        
        cbDosen.addItem("-- Pilih Dosen --");
        for(Dosen dsn : list){
            cbDosen.addItem(dsn.getNama());
        }        
    }
    
    public void loadComboBoxSemester(){
        cbSemester.removeAllItems();
        
        cbSemester.addItem("-- Pilih Semester --");
        for (int i = 0; i < 8; i++){
            cbSemester.addItem(Integer.toString(i));
        }
    }
    
    private void initTable(){
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID KRS");
        tableModel.addColumn("Nama");
        tableModel.addColumn("Mata Kuliah");
        tableModel.addColumn("Dosen");
        tableModel.addColumn("Semester");
        tableModel.addColumn("Sikap");
        tableModel.addColumn("UTS");
        tableModel.addColumn("UAS");
        tableModel.addColumn("Total");
        tableModel.addColumn("Grade");
        tblKrs.setModel(tableModel);
    }
    
    
    public void tampilkanDataKrs(){
        tableModel.setRowCount(0);
        List<Krs> list = controller.ReadKrs();
        
        int totalData = list.size();
        int totalHalaman = (int) Math.ceil((double) totalData / LIMIT_PER_PAGE);
        if (totalHalaman == 0) totalHalaman = 1;
        
        int indeksAwal = (halamanAktif - 1) * LIMIT_PER_PAGE;
        int indeksAkhir = Math.min(indeksAwal + LIMIT_PER_PAGE, totalData);
        
        for (int i = indeksAwal; i < indeksAkhir; i++) {
            Krs krs = list.get(i);
            Object[] row = {
                krs.getIdKrs(), krs.getNama(), krs.getNamaMk(), krs.getDosen(), krs.getSemester()
                    , krs.getNilaiSikap(), krs.getNilaiUts(), krs.getNilaiUas(), krs.getNilaiTotal(), krs.getNilaiHuruf(),
            };
            tableModel.addRow(row);
        }
        
        lbHalaman.setText("Page " + halamanAktif + " of " + totalHalaman);
    

        btnBack.setEnabled(halamanAktif > 1);
        btnNext.setEnabled(halamanAktif < totalHalaman);
        
       
    }
    
    private void updateLabelMahasiswa(){
        if (cbNamaMahasiswa.getSelectedItem() != null){
            String namaDipilih = cbNamaMahasiswa.getSelectedItem().toString();
            Mahasiswa mhs = mhsDAO.getNimByNama(namaDipilih);
            
            
            if (mhs != null){
                lbNimMahasiswa.setText(mhs.getNim());
            }else{
                lbNimMahasiswa.setText("-");
            }
        }
    }
    
    private void updateLabelMkSKS(){
        if(cbMataKuliah.getSelectedItem() != null){
            String Mkdipilih = cbMataKuliah.getSelectedItem().toString();
            MataKuliah mk = mkDAO.getMkSKSbykode(Mkdipilih);
            
            if (mk != null){
                lbMkSks.setText(mk.getNamaMk() + "  |   " + mk.getSks());
            }else{
                lbMkSks.setText("-");
            }
            
        }
    }
    
    public void updateLabelNidnDosen(){
        if (cbDosen.getSelectedItem() != null){
            String dosenDipilih = cbDosen.getSelectedItem().toString();
            Dosen dsn = dsnDAO.getNIDNbyName(dosenDipilih);
            
            if (dsn != null){
                lbNidnDosen.setText(dsn.getNidn());
            }else{
                lbNidnDosen.setText("-");
            }
           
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

        jScrollPane1 = new javax.swing.JScrollPane();
        tblKrs = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cbNamaMahasiswa = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cbMataKuliah = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        cbSemester = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lbNimMahasiswa = new javax.swing.JLabel();
        lbMkSks = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtSikap = new javax.swing.JTextField();
        txtUts = new javax.swing.JTextField();
        txtUas = new javax.swing.JTextField();
        btnDelete = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        cbDosen = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        lbNidnDosen = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        lbHalaman = new javax.swing.JLabel();
        btnNext = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        tblKrs.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblKrs);

        jLabel1.setText("KRS INPUT");

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));

        jLabel2.setText("Nama Mahasiswa");

        cbNamaMahasiswa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbNamaMahasiswa.addActionListener(this::cbNamaMahasiswaActionPerformed);

        jLabel3.setText("Code MataKuliah");

        cbMataKuliah.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbMataKuliah.addActionListener(this::cbMataKuliahActionPerformed);

        jLabel4.setText("Semester");

        cbSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel5.setText("NIM Mahasiswa");

        jLabel6.setText("MK   |   SKS");

        lbNimMahasiswa.setText("-");

        lbMkSks.setText("- ( 0 SKS)");

        jLabel9.setText("NILAI");

        btnDelete.setBackground(new java.awt.Color(255, 51, 51));
        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnSimpan.setBackground(new java.awt.Color(51, 255, 51));
        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(255, 255, 0));
        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        jLabel7.setText("Nama Dosen");

        cbDosen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbDosen.addActionListener(this::cbDosenActionPerformed);

        jLabel8.setText("NIDN Dosen");

        lbNidnDosen.setText("-");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 226, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5)
                            .addComponent(jLabel9)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbNamaMahasiswa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbMataKuliah, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbSemester, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbNimMahasiswa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbMkSks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbDosen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtSikap, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtUts, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtUas, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(lbNidnDosen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cbNamaMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(lbNimMahasiswa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbMataKuliah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lbMkSks))
                .addGap(7, 7, 7)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cbSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cbDosen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(lbNidnDosen))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtSikap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtUts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtUas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        btnSearch.setText("search nama");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        lbHalaman.setText("-");

        btnNext.setText("next  - > ");
        btnNext.addActionListener(this::btnNextActionPerformed);

        btnBack.setText("<-  back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(698, 698, 698))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnBack)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnNext)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbHalaman)
                    .addComponent(btnNext)
                    .addComponent(btnBack))
                .addContainerGap(21, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cbNamaMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbNamaMahasiswaActionPerformed
        // TODO add your handling code here:
        updateLabelMahasiswa();
        
    }//GEN-LAST:event_cbNamaMahasiswaActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        String nim = cbNamaMahasiswa.getSelectedItem().toString();
        String mataKuliah = cbMataKuliah.getSelectedItem().toString();
        
        controller.hapusKrs(nim, mataKuliah);
        tampilkanDataKrs();
        
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        String nama = cbNamaMahasiswa.getSelectedItem().toString();
        String mataKuliah = cbMataKuliah.getSelectedItem().toString();
        String semester = cbSemester.getSelectedItem().toString();
        String dosen = cbDosen.getSelectedItem().toString();
        
        int sikap = 0, uts = 0, uas = 0;
        try {
            sikap = Integer.parseInt(txtSikap.getText().trim());
            uts = Integer.parseInt(txtUts.getText().trim());
            uas = Integer.parseInt(txtUas.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("Gagal: Komponen nilai harus berupa angka bulat, Boss!");
            return;
        }
        
        controller.tambahKrs(nama, mataKuliah, dosen, semester, sikap, uts, uas);
        tampilkanDataKrs();
        
        
        
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        
        String nama = cbNamaMahasiswa.getSelectedItem().toString();
        String mataKuliah = cbMataKuliah.getSelectedItem().toString();
        String semester = cbSemester.getSelectedItem().toString();
        String dosen = cbDosen.getSelectedItem().toString();
        
        int sikap = 0, uts = 0, uas = 0;
        try {
            sikap = Integer.parseInt(txtSikap.getText().trim());
            uts = Integer.parseInt(txtUts.getText().trim());
            uas = Integer.parseInt(txtUas.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println("Gagal: Komponen nilai harus berupa angka bulat, Boss!");
            return;
        }
        
        controller.updateKrs(nama, mataKuliah, dosen, semester, sikap, uts, uas);
        tampilkanDataKrs();
        
        
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void cbMataKuliahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbMataKuliahActionPerformed
        // TODO add your handling code here:
        updateLabelMkSKS();
    }//GEN-LAST:event_cbMataKuliahActionPerformed

    private void cbDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbDosenActionPerformed
        // TODO add your handling code here:
        updateLabelNidnDosen();
    }//GEN-LAST:event_cbDosenActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String keyword = txtSearch.getText().trim();
        tableModel.setRowCount(0);
        
        if (keyword.isEmpty()){
            tampilkanDataKrs();
        }else{
            List<Krs> list = controller.cariKrs(keyword);
            for (Krs krs : list){
                Object[] row = {
                    krs.getIdKrs(), krs.getNama(), krs.getNamaMk(), krs.getDosen(), krs.getSemester()
                        , krs.getNilaiSikap(), krs.getNilaiUts(), krs.getNilaiUas(), krs.getNilaiTotal(), krs.getNilaiHuruf(),
                };
                tableModel.addRow(row);
            }
        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        // TODO add your handling code here:
        halamanAktif++;
        tampilkanDataKrs();
    }//GEN-LAST:event_btnNextActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:

        halamanAktif--;
        tampilkanDataKrs();
    }//GEN-LAST:event_btnBackActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbDosen;
    private javax.swing.JComboBox<String> cbMataKuliah;
    private javax.swing.JComboBox<String> cbNamaMahasiswa;
    private javax.swing.JComboBox<String> cbSemester;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbHalaman;
    private javax.swing.JLabel lbMkSks;
    private javax.swing.JLabel lbNidnDosen;
    private javax.swing.JLabel lbNimMahasiswa;
    private javax.swing.JTable tblKrs;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtSikap;
    private javax.swing.JTextField txtUas;
    private javax.swing.JTextField txtUts;
    // End of variables declaration//GEN-END:variables
}
