package com.mycompany.uts.putra.radit;

import java.util.Scanner;

public class hitungips {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        mahasiswa mhs = new mahasiswa();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlah = input.nextInt();
        input.nextLine();

        for(int i=1; i<=jumlah; i++){

            System.out.println("\nData Mata Kuliah ke-" + i);

            System.out.print("Nama Mata Kuliah: ");
            String nama = input.nextLine();

            System.out.print("Jumlah SKS: ");
            int sks = input.nextInt();
            input.nextLine();

            System.out.print("Nilai Huruf: ");
            String nilai = input.nextLine();

            matakuliah mk = new matakuliah(nama, sks, nilai);

            mhs.tambahMK(mk);
        }

        System.out.println("\nIPS Semester = " + mhs.hitungIPS());
    }
}