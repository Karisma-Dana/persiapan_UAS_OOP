/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.entity;

/**
 *
 * @author karis
 */
public class Mahasiswa {
    
    private String nim;
    private String nama;
    private String jurusan;
    
    
    public Mahasiswa(){
        
    }
    
    public Mahasiswa(String nim, String nama, String jurusan){
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }
    
//    setter 
    public void setNim(String nim){
        this.nim = nim;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public void setJurusan(String jurusan){
        this.jurusan = jurusan;
    }
    
//    getter
    
    
    public String getNim(){
        return nim;
    }
    
    public String getNama(){
        return nama;
    }
        
    public String getJurusan(){
        return jurusan;
    }
    
}
