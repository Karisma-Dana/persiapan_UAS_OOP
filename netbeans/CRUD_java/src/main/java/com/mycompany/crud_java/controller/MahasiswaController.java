/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.controller;


import com.mycompany.crud_java.model.dao.MahasiswaDAO;
import com.mycompany.crud_java.model.entity.Mahasiswa;
import java.util.List;
/**
 *
 * @author karis
 */
public class MahasiswaController {
    
    private final MahasiswaDAO dao = new MahasiswaDAO();
    
    public void simpanMahasiswa(String nim, String nama, String jurusan){
        if (nim.trim().isEmpty() || nama.trim().isEmpty() || jurusan.trim().isEmpty()){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            
            return;
        }
        
        Mahasiswa mhs = new Mahasiswa(nim, nama, jurusan);
        dao.insert(mhs);
    }
    
    public void udateMahasiswa(String nim, String nama, String jurusan){
        if (nim.trim().isEmpty() || nama.trim().isEmpty() || jurusan.trim().isEmpty()){
            System.out.println("Gagal : tolong isi data dengan lengkap");
            
            return;
        }
        
        Mahasiswa mhs = new Mahasiswa(nim, nama, jurusan);
        dao.update(mhs);
        
    }
    
    public void delateMahasiswa(String nim){
        if (nim.trim().isEmpty()){
            System.out.println("gagal : tolong masukan NIM dengan benar");
            return;
        }
        
        dao.delate(nim);
    }
    
    public List<Mahasiswa> ReadMahasiswa(){
        return dao.getAll_data();
    }
    
    
    
    public List<Mahasiswa> cariMahasiswa(String nim){
        
        return dao.searchMahasiswaByNim(nim);
    }
    
}
