/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.controller;

import com.mycompany.crud_java.model.dao.MatakuliahDAO;
import com.mycompany.crud_java.model.entity.MataKuliah;
import java.util.List;

/**
 *
 * @author karis
 */
public class MatakuliahController {
    
    private final MatakuliahDAO dao = new MatakuliahDAO();
    
    
    public void simpanMataKuliah(String kode_mk, String nama_mk, int sks){
        if (kode_mk.trim().isEmpty() || nama_mk.trim().isEmpty() || sks <= 0 ){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            return;
        }
        
        MataKuliah mk = new MataKuliah(kode_mk, nama_mk, sks);
        dao.insert(mk);
    }
    
    
    public void updateMataKuliah(String kode_mk, String nama_mk, int sks){
        if (kode_mk.trim().isEmpty() || nama_mk.trim().isEmpty() || sks <= 0 ){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            return;
        }
        
        MataKuliah mk = new MataKuliah(kode_mk, nama_mk, sks);
        dao.update(mk);
    }
    
    public void delete(String kode_mk){
        if (kode_mk.trim().isEmpty()){
            System.out.println("Gagal : tolong masukan kode_mk dengan benar");
            return;
        
        }
        
        dao.delate(kode_mk);
    }
    
    public List<MataKuliah> ReadMataKuliah(){
        return dao.getAll_data();
    }
    
    public List<MataKuliah> cariMataKuliah(String nama_mk){
        return dao.serachMkbyNama(nama_mk);
    }
        
    
    
    
    
}
