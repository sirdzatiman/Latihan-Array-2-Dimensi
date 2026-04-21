/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaan1;

/**
 *
 * @author Sirdzat
 */
public class Percobaan2 {
    public static void main(String[] args) {
     String data[][] = {
            {"ABDUL", "085646668991", "Kediri"},
            {"KUSNO", "085646668992", "Trenggalek"},
            {"PONIRAN", "085646668999", "Bojonegoro"}
        };

        System.out.println("NAMA\t\tALAMAT\t\tTELEPON");

        for (int i = 0; i < data.length; i++) {
            String nama = data[i][0];
            String telepon = data[i][1];
            String alamat = data[i][2];

            String tabNama = (nama.length() < 8) ? "\t\t" : "\t";

            String tabAlamat = (alamat.length() < 8) ? "\t\t" : "\t";
            System.out.println(nama + tabNama + alamat + tabAlamat + telepon);
        }
    
}
}
