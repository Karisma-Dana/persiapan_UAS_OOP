/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.entity;

/**
 *
 * @author karis
 */
public class Dosen {
    
    private String nidn;
    private String nama;
    private String gelar;
    
    public Dosen(){
        
    }
    
    public Dosen(String nidn, String nama, String gelar){
        this.nidn = nidn;
        this.nama = nama;
        this.gelar = gelar;
    }
    
//    setter 
    public void setNidn(String nidn){
        this.nidn = nidn;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public void setGelar(String gelar){
        this.gelar = gelar;
    }
    
    
//    getter
    public String getNidn(){
        return nidn;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getGelar(){
        return gelar;
    }
    
    
}
