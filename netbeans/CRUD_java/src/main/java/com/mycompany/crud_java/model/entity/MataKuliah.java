/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.entity;


/**
 *
 * @author karis
 */
public class MataKuliah {
    
    private String kodeMk;
    private String namaMk;
    private int sks;
    
    
    
    public MataKuliah(){
        
    }
    
    public MataKuliah(String kodeMk, String namaMk, int sks){
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
        
    }
    
//    setter
    public void setKodeMk(String kodeMk){
        this.kodeMk = kodeMk;
    }
    
    public void setNamaMk(String namaMk){
        this.namaMk = namaMk;
    }
    public void setSks(int sks){
        this.sks = sks;
    }
    
    public String getKodeMk(){
        return kodeMk;
    }
    
    public String getNamaMk(){
        return namaMk;
    }
    
    public int getSks(){
        return sks;
    }
    
    
    
}
