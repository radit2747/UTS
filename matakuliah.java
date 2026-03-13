package com.mycompany.uts.putra.radit;

public class matakuliah {
    
    private final String daftarmk;
    private int sks;
    private String nilaiHuruf;

    public matakuliah(String daftarmk, int sks, String nilaiHuruf){
        this.daftarmk = daftarmk;
        this.sks = sks;
        this.nilaiHuruf = nilaiHuruf;
    }

    public double getBobot(){
        switch(nilaiHuruf){
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            case "E": return 0.0;
            default: return 0.0;
        }
    }

    public double hitungMutu(){
        return getBobot() * sks;
    }

    public int getSks(){
        return sks;
    }
}