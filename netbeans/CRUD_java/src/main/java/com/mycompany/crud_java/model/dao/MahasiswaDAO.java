/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.dao;


import com.mycompany.crud_java.config.koneksi;
import com.mycompany.crud_java.model.entity.Mahasiswa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author karis
 */
public class MahasiswaDAO {
    
//    system CRUD
    
//    CREATE
    public void insert(Mahasiswa mhs){
        
        String querySQL = "INSERT INTO mahasiswa (nim, nama, jurusan) VALUES (?, ?, ?)";
        try(Connection conn = koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            
            ps.setString(1, mhs.getNim());
            ps.setString(2, mhs.getNama());
            ps.setString(3, mhs.getJurusan());
            
            ps.executeUpdate();
            
            System.out.println("Data mahasiswa berhasil disimpan icikbos");
                
            
        }catch(SQLException e){
            System.out.println("Gagal insert data : " + e.getMessage());
        }
    }
    
    
//    UPDATE 
    public void update(Mahasiswa mhs){
        String querySQL = "UPDATE mahasiswa SET nama = ?, jurusan = ? WHERE nim = ?";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, mhs.getNama());
            ps.setString(2, mhs.getJurusan());
            ps.setString(3, mhs.getNim());
            
            ps.executeUpdate();
            System.out.println("Data mahasiswa berhasil diupdate icikbos");
            
        }catch(SQLException e){
            System.out.println("Gagal update data : " + e.getMessage());
        }
    }
    
//    DELATE 
    public void delate(String nim){
        String querySQL = "DELETE FROM mahasiswa WHERE nim = ?;";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            // looping nyari data;
            ps.setString(1, nim);
            ps.executeUpdate();
            
            System.out.println("Data mahasiwa berhasil dihapus iciboss");
            
        }catch(SQLException e){
            System.out.println("Gagal delete data : " + e.getMessage());
        
        }
    }
    
    
//    READ
    public List<Mahasiswa> getAll_data(){
        List<Mahasiswa> listMahasiswa = new ArrayList<>();
        String querySQL = "SELECT * FROM mahasiswa";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL);
                ResultSet rs = ps.executeQuery()){
            
            while(rs.next()){
                Mahasiswa mhs = new Mahasiswa();
                mhs.setNim(rs.getString("nim"));
                mhs.setNama(rs.getString("nama"));
                mhs.setJurusan(rs.getString("jurusan"));
                
                listMahasiswa.add(mhs);
            }
            
        }catch(SQLException e){
            System.out.println("Gagal membaca data : " + e.getMessage());
        }
        
        return listMahasiswa;
               
    }
    
    public Mahasiswa getNimByNama(String nama){
        Mahasiswa mhs = null;
        String querySQL = "SELECT * FROM mahasiswa WHERE nama = ? ";
        
       try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
           
           ps.setString(1, nama);
           try(ResultSet rs = ps.executeQuery()){
               
               if (rs.next()){
                   mhs = new Mahasiswa();
                   mhs.setNim(rs.getString("nim"));
                   mhs.setNama(rs.getString("nama"));
                   mhs.setJurusan(rs.getString("jurusan"));
               }
           }
            
        }catch(SQLException e){
            System.out.println("Gagal mengambil data : " + e.getMessage());
        }
       
       return mhs;
    }
    
    public List<Mahasiswa> searchMahasiswaByNim(String nim){
        List <Mahasiswa> list = new ArrayList<>();
        
        String querySQL = "SELECT * FROM mahasiswa WHERE nim LIKE ? ";
        
        try (Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, "%" + nim + "%");
            
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Mahasiswa mhs = new Mahasiswa();
                    mhs.setNim(rs.getString("nim"));
                    mhs.setNama(rs.getString("nama"));
                    mhs.setJurusan(rs.getString("jurusan"));
                    list.add(mhs);
                }
            }
            
            
        }catch(SQLException e){
            System.out.println("Gagal mencari data mahasiswa: " + e.getMessage());
        }
        
        
        
        return list;
        
        
    }
    
}
