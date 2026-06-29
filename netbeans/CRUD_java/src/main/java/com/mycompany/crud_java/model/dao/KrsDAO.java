/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.dao;


import com.mycompany.crud_java.config.koneksi;
import com.mycompany.crud_java.model.entity.Krs;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author karis
 */
public class KrsDAO {
    
    public void insert(Krs krs){
        String sql = "INSERT INTO krs (nama, nama_mk, dosen, semester, nilai_sikap, nilai_uts, nilai_uas, nilai_total, nilai_huruf) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = koneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, krs.getNama());
            ps.setString(2, krs.getNamaMk());
            ps.setString(3, krs.getDosen());
            ps.setString(4, krs.getSemester());
            ps.setInt(5, krs.getNilaiSikap());
            ps.setInt(6, krs.getNilaiUts());
            ps.setInt(7, krs.getNilaiUas());
            ps.setInt(8, krs.getNilaiTotal());
            ps.setString(9, krs.getNilaiHuruf());
            
            ps.executeUpdate();
            System.out.println("KRS dan 3 Komponen Nilai berhasil disimpan, Boss!");
        } catch (SQLException e) {
            System.out.println("Gagal insert KRS: " + e.getMessage());
        }
    }
    
    public void update(Krs krs) {
    String sql = "UPDATE krs SET semester = ?, nilai_sikap = ?, nilai_uts = ?, nilai_uas = ?, nilai_total = ?, nilai_huruf = ?, dosen = ? WHERE nama = ? AND nama_mk = ?";
    
    try (Connection conn = koneksi.getKoneksi();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, krs.getSemester());
        ps.setInt(2, krs.getNilaiSikap());
        ps.setInt(3, krs.getNilaiUts());
        ps.setInt(4, krs.getNilaiUas());
        ps.setInt(5, krs.getNilaiTotal());
        ps.setString(6, krs.getNilaiHuruf());
        ps.setString(7, krs.getDosen());
        

        ps.setString(8, krs.getNama());
        ps.setString(9, krs.getNamaMk());
        
        ps.executeUpdate();
        System.out.println("Data nilai KRS berhasil diubah, Boss!");
        
    } catch (SQLException e) {
        System.out.println("Gagal update KRS: " + e.getMessage());
    }
}
    
    
    public void delete(String nama, String nama_mk) {
    String sql = "DELETE FROM krs WHERE nama = ? AND nama_mk = ?";
    
    try (Connection conn = koneksi.getKoneksi();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, nama);
        ps.setString(2, nama_mk);
        
        ps.executeUpdate();
        System.out.println("Data KRS berhasil dihapus, Boss!");
        
    } catch (SQLException e) {
        System.out.println("Gagal hapus KRS: " + e.getMessage());
    }
}
    
    
    
    
    public List<Krs> getAllKrs() {
        List<Krs> list = new ArrayList<>();
        String sql = "SELECT * FROM krs";
        try (Connection conn = koneksi.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Krs krs = new Krs();
                krs.setIdKrs(rs.getInt("id_krs"));
                krs.setNim(rs.getString("nama"));
                krs.setKodeMk(rs.getString("nama_mk"));
                krs.setDosen(rs.getString("dosen"));
                krs.setSemester(rs.getString("semester"));
                krs.setNilaiSikap(rs.getInt("nilai_sikap"));
                krs.setNilaiUts(rs.getInt("nilai_uts"));
                krs.setNilaiUas(rs.getInt("nilai_uas"));
                krs.setNilaiTotal(rs.getInt("nilai_total"));
                krs.setNilaiHuruf(rs.getString("nilai_huruf"));
                list.add(krs);
            }
        } catch (SQLException e) {
            System.out.println("Gagal mengambil data KRS: " + e.getMessage());
        }
        return list;
    }
    
    public List<Krs> searchKrsbyName(String nama){
        List<Krs> list = new ArrayList<>();
        
        String querySQL = "SELECT * FROM krs WHERE nama LIKE ? ";
        
        try (Connection conn = koneksi.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(querySQL)){
            
            ps.setString(1, "%" + nama + "%");
            
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Krs krs = new Krs();
                    krs.setIdKrs(rs.getInt("id_krs"));
                    krs.setNim(rs.getString("nama"));
                    krs.setKodeMk(rs.getString("nama_mk"));
                    krs.setDosen(rs.getString("dosen"));
                    krs.setSemester(rs.getString("semester"));
                    krs.setNilaiSikap(rs.getInt("nilai_sikap"));
                    krs.setNilaiUts(rs.getInt("nilai_uts"));
                    krs.setNilaiUas(rs.getInt("nilai_uas"));
                    krs.setNilaiTotal(rs.getInt("nilai_total"));
                    krs.setNilaiHuruf(rs.getString("nilai_huruf"));
                    list.add(krs);
                }
            }
            
            
        }catch(SQLException e){
            System.out.println("Gagal mencari data krs: " + e.getMessage());
        }
        
        
        
        return list;
        
        
    }
    
    
    
}
