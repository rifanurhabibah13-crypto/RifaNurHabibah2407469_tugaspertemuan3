/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas2pbo;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class Tugas2PBO {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("== Pengecekan Karakter Pola Konsonan-Vokal-Konsonan ==");
        
        System.out.println("Masukkan karakter pertama: ");
        char huruf1 = input.next().charAt(0);
        
        System.out.println("Masukkan karakter kedua: ");
        char huruf2 = input.next().charAt(0);
        
        System.out.println("Masukkan karakter kedua: ");
        char huruf3 = input.next().charAt(0);
        
        if(!Vokal(huruf1) && Vokal(huruf2) && !Vokal(huruf3)) {
        System.out.println("\nHasil Pemeriksaan: '" + huruf1 + huruf2 + huruf3 + "'adalah karakter dengan pola KVK (Benar)");
        }else{
        System.out.println("nHasil Pemeriksaan: '" + huruf1 + huruf2 + huruf3 + "'adalah karakter dengan pola bukan KVK (Salah)");
        }
    }
    public static boolean Vokal(char huruf) {
        return huruf == 'a' || huruf == 'i' || huruf == 'u' || huruf =='e' || huruf =='o';
    }
}
