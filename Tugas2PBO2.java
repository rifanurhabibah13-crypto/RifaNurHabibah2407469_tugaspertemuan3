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

public class Tugas2PBO2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Pengecekan Bangun Ruang Kubus ---");
        
        System.out.print("Masukkan sisi pertama (panjang): ");
        double s1 = input.nextDouble();

        System.out.print("Masukkan sisi kedua (lebar): ");
        double s2 = input.nextDouble();

        System.out.print("Masukkan sisi ketiga (tinggi): ");
        double s3 = input.nextDouble();
        
        if (s1 == s2 && s2 == s3) {
            System.out.println("\nHasil: " + s1 + ", " + s2 + ", " + s3 + " -> Termasuk Kubus");
        } else {
            System.out.println("\nHasil: " + s1 + ", " + s2 + ", " + s3 + " -> Bukan Kubus");
        }
    }
}