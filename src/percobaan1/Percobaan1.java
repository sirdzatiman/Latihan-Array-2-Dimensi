package percobaan1;

import javax.swing.JOptionPane;

/**
 * @author Sirdzat
 */
public class Percobaan1 {

    public static void main(String[] args) {
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };
        System.out.println("  ARRAY AWAL  ");
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.println();
        }
        double totalJumlah = 0;
        int totalElemen = 0;
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) {
                totalJumlah += data[a][b];
                totalElemen++;
            }
        }
        double rataRata = totalJumlah / totalElemen;
        int jumlahKolomGanjil = 0;
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) { 
                if (b % 2 != 0) {
                    jumlahKolomGanjil += data[a][b];
                }
            }
        }
        boolean adaTukar = false;
        String pesanB = "";
        try {
            String inputCari = JOptionPane.showInputDialog(null, "Masukkan angka yang ingin dicari di array:", "Pencarian", JOptionPane.QUESTION_MESSAGE);
            if (inputCari != null && !inputCari.isEmpty()) {
                int angkaDicari = Integer.parseInt(inputCari);
                String inputGanti = JOptionPane.showInputDialog(null, "Masukkan angka baru untuk mengganti " + angkaDicari + ":", "Penggantian", JOptionPane.QUESTION_MESSAGE);
                if (inputGanti != null && !inputGanti.isEmpty()) {
                    int angkaPengganti = Integer.parseInt(inputGanti);
                    for (int a = 0; a < data.length; a++) {
                        for (int b = 0; b < data[a].length; b++) {
                            if (data[a][b] == angkaDicari) {
                                data[a][b] = angkaPengganti;
                                adaTukar = true;
                            }
                        }
                    }
                    pesanB = "Angka " + angkaDicari + " berhasil diganti menjadi " + angkaPengganti;
                }
            }
        } catch (NumberFormatException e) {
            pesanB = "[Error] Input harus berupa angka!";
        }
        System.out.println("\n  HASIL PERHITUNGAN BERURUTAN ");
        System.out.println("\nA.Rata-rata nilai array : " + rataRata);
        System.out.println("\nB." + (adaTukar ? pesanB : "Tidak ada angka yang ditukar."));
        System.out.println("  Array Setelah Penukaran :");
        for (int a = 0; a < data.length; a++) {
            System.out.print("  ");
            for (int b = 0; b < data[0].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.println();
        }
        System.out.println("\nC.Total penjumlahan kolom ganjil (indeks 1, 3, 5, 7) : " + jumlahKolomGanjil);
    }
}
