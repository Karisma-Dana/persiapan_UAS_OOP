/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.controller;


import com.mycompany.crud_java.model.dao.DosenDAO;
import com.mycompany.crud_java.model.entity.Dosen;
import java.util.List;
/**
 *
 * @author karis
 */
public class DosenController {
    
    private final DosenDAO dao = new DosenDAO();
    
    public void simpanDosen(String nidn, String nama, String gelar){
        if (nidn.trim().isEmpty() || nama.trim().isEmpty() || gelar.trim().isEmpty()){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            return;
        }
        Dosen dsn = new Dosen(nidn, nama, gelar);
        
        dao.insert(dsn);
    }
    
    public void updateDosen(String nidn, String nama, String gelar){
        if (nidn.trim().isEmpty() || nama.trim().isEmpty() || gelar.trim().isEmpty()){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            return;
        }
        Dosen dsn = new Dosen(nidn, nama, gelar);
        
        dao.update(dsn);
       
    }
    
    
    public void delateDosen(String nidn){
        
        if (nidn.trim().isEmpty()){
            System.out.println("tolong masukan data NIDN dengan benar");
            return;
        }
        
        dao.delete(nidn);
            
    }
    
    public List<Dosen> readDosen(){
        return dao.getAll_data();
    }
    
    public List<Dosen> cariDosen(String nama){
        return dao.searchDosenBynama(nama);
    }
    
}
