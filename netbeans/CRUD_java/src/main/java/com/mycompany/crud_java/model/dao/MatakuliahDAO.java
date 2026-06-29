/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.dao;

import com.mycompany.crud_java.config.koneksi;
import com.mycompany.crud_java.model.entity.MataKuliah;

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
public class MatakuliahDAO{
    public void insert(MataKuliah mk){
        
        String querySQL = "INSERT INTO matakuliah (kode_mk, nama_mk, sks) VALUES (?, ?, ?)";
        try(Connection conn = koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, mk.getKodeMk());
            ps.setString(2, mk.getNamaMk());
            ps.setInt(3, mk.getSks());
            
            ps.executeUpdate();
            
            System.out.println("Data MataKuliah berhasil disimpan icikbos");
                
            
        }catch(SQLException e){
            System.out.println("Gagal insert data : " + e.getMessage());
        }
    }
    
    
    public void update(MataKuliah mk){
        
        String querySQL = "UPDATE matakuliah SET nama_mk = ?, sks = ? WHERE kode_mk = ?";
        try(Connection conn = koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            
            ps.setString(1, mk.getNamaMk());
            ps.setInt(2, mk.getSks());
            ps.setString(3, mk.getKodeMk());
            
            ps.executeUpdate();
            
            System.out.println("Data MataKuliah berhasil diUpdate icikbos");
                
            
        }catch(SQLException e){
            System.out.println("Gagal insert data : " + e.getMessage());
        }
    }
    
    public void delate(String kode_mk){
        String querySQL = "DELETE FROM matakuliah WHERE kode_mk = ?;";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            // looping nyari data;
            ps.setString(1, kode_mk);
            ps.executeUpdate();
            
            System.out.println("Data MataKuliah berhasil dihapus iciboss");
            
        }catch(SQLException e){
            System.out.println("Gagal delete data : " + e.getMessage());
        
        }
    }
    
    public List<MataKuliah> getAll_data(){
        List<MataKuliah> listMataKuliah = new ArrayList<>();
        String querySQL = "SELECT * FROM matakuliah";
        
        try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL);
                ResultSet rs = ps.executeQuery()){
            
            while(rs.next()){
                MataKuliah mk = new MataKuliah();
                mk.setKodeMk(rs.getString("kode_mk"));
                mk.setNamaMk(rs.getString("nama_mk"));
                mk.setSks(rs.getInt("sks"));
                
                listMataKuliah.add(mk);
            }
            
        }catch(SQLException e){
            System.out.println("Gagal membaca data : " + e.getMessage());
        }
        
        return listMataKuliah;
               
    }
    
    
    
    public MataKuliah getMkSKSbykode(String namaMk){
        MataKuliah mk = null;
        String querySQL = "SELECT * FROM matakuliah WHERE nama_mk = ? ";
        
       try(Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
           
           ps.setString(1, namaMk);
           try(ResultSet rs = ps.executeQuery()){
               
               if (rs.next()){
                   mk = new MataKuliah();
                   mk.setKodeMk(rs.getString("kode_mk"));
                   mk.setNamaMk(rs.getString("nama_mk"));
                   mk.setSks(Integer.parseInt(rs.getString("sks")));
               }
           }
            
        }catch(SQLException e){
            System.out.println("Gagal mengambil data : " + e.getMessage());
        }
       
       return mk;
    }
    
        public List<MataKuliah> serachMkbyNama(String nama_mk){
        List <MataKuliah> list = new ArrayList<>();
        
        String querySQL = "SELECT * FROM matakuliah WHERE nama_mk LIKE ?";
        
        try (Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, "%" + nama_mk + "%");
            
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    MataKuliah mk = new MataKuliah();
                    mk.setKodeMk(rs.getString("kode_mk"));
                    mk.setNamaMk(rs.getString("nama_mk"));
                     mk.setSks(Integer.parseInt(rs.getString("sks")));
                    list.add(mk);
                }
            }
            
            
        }catch(SQLException e){
            System.out.println("Gagal mencari data MataKuliah: " + e.getMessage());
        }
        
        
        
        return list;
        
        
    }
    
        
        
        
    
        
        

        
        
       
    
    
    
    
}
