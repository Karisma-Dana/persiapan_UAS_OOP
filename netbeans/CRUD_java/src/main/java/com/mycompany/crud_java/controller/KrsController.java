/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.controller;


import com.mycompany.crud_java.model.dao.KrsDAO;
import com.mycompany.crud_java.model.entity.Krs;
import java.util.List;
/**
 *
 * @author karis
 */
public class KrsController {
    
    private final KrsDAO dao = new KrsDAO();
    
    public void tambahKrs(String nama, String nama_mk, String dosen, String semester, int sikap, int uts, int uas){
        if (nama.trim().isEmpty() || nama_mk.trim().isEmpty() || semester.trim().isEmpty() || dosen.trim().isEmpty()) {
            System.out.println("Gagal: Data identitas tidak boleh kosong, Boss!");
            return;
        }
        
        int nilaiTotal = (int)((sikap * 0.20) + (uts * 0.30) + (uas * 0.50));
        
        String nilaiHuruf;
        if (nilaiTotal >= 85) {
            nilaiHuruf = "A";
        } else if (nilaiTotal >= 70) {
            nilaiHuruf = "B";
        } else if (nilaiTotal >= 55) {
            nilaiHuruf = "C";
        } else if (nilaiTotal >= 40) {
            nilaiHuruf = "D";
        } else {
            nilaiHuruf = "E";
        }
        
        Krs krs = new Krs(nama, nama_mk, dosen, semester, sikap, uts, uas, nilaiTotal, nilaiHuruf);
        dao.insert(krs);
        
        
    }
    
    public void updateKrs(String nama, String nama_mk, String dosen, String semester, int sikap, int uts, int uas){
        if (nama.trim().isEmpty() || nama_mk.trim().isEmpty() || semester.trim().isEmpty() || dosen.trim().isEmpty()) {
            System.out.println("Gagal: Data identitas tidak boleh kosong, Boss!");
            return;
        }
        
        int nilaiTotal = (int)((sikap * 0.20) + (uts * 0.30) + (uas * 0.50));
        
        String nilaiHuruf;
        if (nilaiTotal >= 85) {
            nilaiHuruf = "A";
        } else if (nilaiTotal >= 70) {
            nilaiHuruf = "B";
        } else if (nilaiTotal >= 55) {
            nilaiHuruf = "C";
        } else if (nilaiTotal >= 40) {
            nilaiHuruf = "D";
        } else {
            nilaiHuruf = "E";
        }
        
        Krs krs = new Krs(nama, nama_mk, dosen,  semester, sikap, uts, uas, nilaiTotal, nilaiHuruf);
        dao.update(krs);
        
        
    }
    
    
    public void hapusKrs(String nama, String nama_mk){
        if (nama.trim().isEmpty() || nama_mk.trim().isEmpty()){
            System.out.println("Gagal : tolong masukan data nim dan kode_mk dengan benar");
            return;
        }
        dao.delete(nama, nama_mk);
    }
    
    public List<Krs> ReadKrs(){
        return dao.getAllKrs();
    }
    
    public List<Krs> cariKrs(String nama){
        return dao.searchKrsbyName(nama);
        
    }
        
    
    
}
