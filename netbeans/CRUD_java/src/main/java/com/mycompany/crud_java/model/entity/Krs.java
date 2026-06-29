/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.model.entity;

/**
 *
 * @author karis
 */
public class Krs {
    
    private int idKrs;
    private String nama;
    private String namaMk;
    
    private String dosen;
    private String semester;
    private int nilaiSikap;
    private int nilaiUts;
    private int nilaiUas;
    private int nilaiTotal;
    private String nilaiHuruf;

    public Krs() {
        
    }

    public Krs(String nama, String namaMk, String dosen, String semester, int nilaiSikap, int nilaiUts, int nilaiUas, int nilaiTotal, String nilaiHuruf) {
        this.nama = nama;
        this.namaMk = namaMk;
        this.dosen = dosen;
        this.semester = semester;
        this.nilaiSikap = nilaiSikap;
        this.nilaiUts = nilaiUts;
        this.nilaiUas = nilaiUas;
        this.nilaiTotal = nilaiTotal;
        this.nilaiHuruf = nilaiHuruf;
    }

    public int getIdKrs() {
        return idKrs;
    }

    public String getNama() {
        return nama;
    }

    public String getNamaMk() {
        return namaMk;
    }
    
    
    public String getDosen() {
        return dosen;
    }

    public String getSemester() {
        return semester;
    }

    public int getNilaiSikap() {
        return nilaiSikap;
    }

    public int getNilaiUts() {
        return nilaiUts;
    }

    public int getNilaiUas() {
        return nilaiUas;
    }

    public int getNilaiTotal() {
        return nilaiTotal;
    }

    public String getNilaiHuruf() {
        return nilaiHuruf;
    }

    public void setIdKrs(int idKrs) {
        this.idKrs = idKrs;
    }

    public void setNim(String nama) {
        this.nama = nama;
    }

    public void setKodeMk(String namaMk) {
        this.namaMk = namaMk;
    }
    public void setDosen(String dosen) {
        this.dosen = dosen;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public void setNilaiSikap(int nilaiSikap) {
        this.nilaiSikap = nilaiSikap;
    }

    public void setNilaiUts(int nilaiUts) {
        this.nilaiUts = nilaiUts;
    }

    public void setNilaiUas(int nilaiUas) {
        this.nilaiUas = nilaiUas;
    }

    public void setNilaiTotal(int nilaiTotal) {
        this.nilaiTotal = nilaiTotal;
    }

    public void setNilaiHuruf(String nilaiHuruf) {
        this.nilaiHuruf = nilaiHuruf;
    }
    
    
    
    
    
    
}
