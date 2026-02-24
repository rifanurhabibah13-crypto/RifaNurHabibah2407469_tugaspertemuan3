/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas2pbo;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class Tugas2PBO3 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Perhitungan Durasi Bekerja ===");
        System.out.print("Jam Masuk: ");
        int jamMasuk = input.nextInt();
       
        System.out.print("Jam Keluar: ");
        int jamKeluar = input.nextInt();
        
        int lamaBekerja;
        if (jamKeluar >= jamMasuk) {
            lamaBekerja = jamKeluar - jamMasuk;
        } else {
            lamaBekerja = (jamKeluar + 12) - jamMasuk;
        }
    
        System.out.println("Lama Bekerja " + lamaBekerja + " Jam");
    }
}
