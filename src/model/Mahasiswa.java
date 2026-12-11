/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


/**
 *
 * @author Lenovo
 */
public class Mahasiswa {

    private String nim;
    private String nama;
    private String prodi;
    private double ipk;
    
        public Mahasiswa(String nim, String nama, String prodi, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.ipk = ipk;
    }

    public String getNim()   { return nim; }
    public String getNama()  { return nama; }
    public String getProdi() { return prodi; }
    public double getIpk()   { return ipk; }

    // Tugas 9.1 - predikat kelulusan berdasarkan IPK
    // Cumlaude >= 3.51, Sangat Memuaskan >= 3.00, Memuaskan < 3.00
    public String getPredikat() {
        if (ipk >= 3.51) {
            return "Cumlaude";
        } else if (ipk >= 3.00) {
            return "Sangat Memuaskan";
        } else {
            return "Memuaskan";
        }
    }

    public void setNim(String nim)     { this.nim = nim; }
    public void setNama(String nama)   { this.nama = nama; }
    public void setProdi(String prodi) { this.prodi = prodi; }
    public void setIpk(double ipk)     { this.ipk = ipk; }
}
