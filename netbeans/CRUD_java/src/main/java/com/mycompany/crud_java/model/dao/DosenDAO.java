/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.dao;


import com.mycompany.crud_java.config.koneksi;
import com.mycompany.crud_java.model.entity.Dosen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import java.util.ArrayList;
import java.util.List;
/**

/**
 *
 * @author karis
 */
public class DosenDAO {
    
    public void insert(Dosen dsn){
        String querySQL = "INSERT INTO dosen (nidn, nama, gelar) VALUES (?, ?, ?)";
        try(Connection conn = koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            
            ps.setString(1, dsn.getNidn());
            ps.setString(2, dsn.getNama());
            ps.setString(3, dsn.getGelar());
            
            ps.executeUpdate();
            
            System.out.println("Data Dosen berhasil disimpan icikbos");
                
            
        }catch(SQLException e){
            System.out.println("Gagal insert data : " + e.getMessage());
        }
    }
    
    public void update(Dosen dsn){
        String querySQL = "UPDATE dosen SET nama = ?, gelar = ? WHERE nidn = ?";
        try(Connection conn = koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            
            ps.setString(1, dsn.getNama());
            ps.setString(2, dsn.getGelar());
            ps.setString(3, dsn.getNidn());
            
            ps.executeUpdate();
            
            System.out.println("Data Dosen berhasil disimpan icikbos");
                
            
        }catch(SQLException e){
            System.out.println("Gagal insert data : " + e.getMessage());
        }
    }
    
    
//    DELATE
    public void delete(String nidn){
        String querySQL = "DELETE FROM dosen WHERE nidn = ? ";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            // looping nyari data;
            ps.setString(1, nidn);
            ps.executeUpdate();
            
            System.out.println("Data Dosen berhasil dihapus iciboss");
            
        }catch(SQLException e){
            System.out.println("Gagal delete data : " + e.getMessage());
        
        }
    }
    
    
    public List<Dosen> getAll_data(){
        List<Dosen> listDosen = new ArrayList<>();
        String querySQL = "SELECT * FROM dosen";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL);
                ResultSet rs = ps.executeQuery()){
            
            while(rs.next()){
                Dosen dsn = new Dosen();
                dsn.setNidn(rs.getString("nidn"));
                dsn.setNama(rs.getString("nama"));
                dsn.setGelar(rs.getString("gelar"));
                
                listDosen.add(dsn);
            }
            
        }catch(SQLException e){
            System.out.println("Gagal membaca data : " + e.getMessage());
        }
        
        return listDosen;
    }
    
    public Dosen getNIDNbyName(String nama){
        Dosen dsn = null;
        String querySQL = "SELECT * FROM dosen WHERE nama = ? ";
        
       try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
           
           ps.setString(1, nama);
           try(ResultSet rs = ps.executeQuery()){
               
               if (rs.next()){
                   dsn = new Dosen();
                   dsn.setNidn(rs.getString("nidn"));
                   dsn.setNama(rs.getString("nama"));
                   dsn.setGelar(rs.getString("gelar"));
               }
           }
            
        }catch(SQLException e){
            System.out.println("Gagal mengambil data : " + e.getMessage());
        }
       
       return dsn;
    }
    
    
    
    public List<Dosen> searchDosenBynama(String nama){
        List<Dosen> list = new ArrayList<>();
        String querySQL = "SELECT * FROM dosen WHERE nama LIKE ?";
        
        try (Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, "%" + nama + "%");
            
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Dosen dsn = new Dosen();
                    dsn.setNidn(rs.getString("nidn"));
                    dsn.setNama(rs.getString("nama"));
                    dsn.setGelar(rs.getString("gelar"));
                    list.add(dsn);
                }
            }
            
            
        }catch(SQLException e){
            System.out.println("Gagal mencari data dosen: " + e.getMessage());
        }
        
        
       return list;
        
    }
        
    
}
