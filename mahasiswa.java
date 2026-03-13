package com.mycompany.uts.putra.radit;

import java.util.ArrayList;

public class mahasiswa {

    private ArrayList<matakuliah> daftarmk = new ArrayList<>();

    public void tambahMK(matakuliah mk){
        daftarmk.add(mk);
    }

    public double hitungIPS(){

        double totalMutu = 0;
        int totalSks = 0;

        for(matakuliah mk : daftarmk){
            totalMutu += mk.hitungMutu();
            totalSks += mk.getSks();
        }

        System.out.println("\nTotal SKS = " + totalSks);
        System.out.println("Total Bobot Nilai = " + totalMutu);

        return totalMutu / totalSks;
    }
}