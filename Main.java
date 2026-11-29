
package com.domain.project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi Pratama", "2440001",
                "Teknik Informatika", 3.75);

        daftar[1] = new Mahasiswa("Budi Santoso", "2440002",
                "Sistem Informasi", 3.40);

        daftar[2] = new Mahasiswa("Citra Lestari", "2440003",
                "Teknik Informatika", 3.90);

        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004",
                "Teknik Industri", 3.00);

        daftar[4] = new Mahasiswa("Bulan Suci", "2440005",
                "Akuntansi", 3.20);

        int pilihan = -1;

        while (pilihan != 0) {

            System.out.println("\n==============================");
            System.out.println("        MENU PROGRAM");
            System.out.println("==============================");
            System.out.println("1. Soal 1: Pembuatan Class dan Object -> Data Mahasiswa");
            System.out.println("2. Soal 2: Menerapkan Enkapsulasi dan Method -> Update IPK");
            System.out.println("3. Soal 3: Menentukan Predikat Akademik -> Predikat Akademik");
            System.out.println("0. Keluar");
            System.out.println("==============================");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(input.nextLine());

                switch (pilihan) {


                case 1:
                	System.out.println("\n=== Data Mahasiswa ===");

                	for (int i = 0; i < daftar.length; i++) {
                		daftar[i].tampilkanInfo();
                		System.out.println();
                	}
                	break;

                    case 2:
                        System.out.println("\n=== UPDATE IPK MAHASISWA ===");

                        System.out.print("Masukkan NIM: ");
                        String nimCari = input.nextLine();

                        Mahasiswa ditemukan = null;

                        for (int i = 0; i < daftar.length; i++) {
                            if (daftar[i].getNim().equals(nimCari)) {
                                ditemukan = daftar[i];
                                break;
                            }
                        }

                        if (ditemukan != null) {

                            System.out.print("Masukkan IPK baru: ");

                            try {
                                double ipkBaru = Double.parseDouble(
                                    input.nextLine().replace(',', '.')
                                );

                                if (ipkBaru >= 0 && ipkBaru <= 4) {

                                    ditemukan.updateIpk(ipkBaru);

                                    System.out.println("\n=== Data Mahasiswa ===");
                                    ditemukan.tampilkanInfo();

                                    System.out.println("Status: "
                                            + ditemukan.cekKelulusan());

                                } else {
                                    System.out.println(
                                        "IPK harus antara 0 sampai 4!"
                                    );
                                }

                            } catch (NumberFormatException e) {
                                System.out.println("Input IPK tidak valid!");
                            }

                        } else {
                            System.out.println("Mahasiswa tidak ditemukan!");
                        }
                        break;




                    case 3: {

   
                    	System.out.println("\n=== PREDIKAT AKADEMIK ===");

                    	System.out.print("Masukkan NIM mahasiswa: ");

                    		String nimPredikat = input.nextLine();

                    	Mahasiswa mahasiswaDicari = null;

                    		// Mencari mahasiswa berdasarkan NIM
                    		for (int i = 0; i < daftar.length; i++) {

    	   if (daftar[i].getNim().equals(nimPredikat)) {

    		   mahasiswaDicari = daftar[i];
    		   break;
        }
    }

                    		// Menampilkan hasil pencarian
                   		if (mahasiswaDicari != null) {

                   			mahasiswaDicari.tampilkanInfo();

                   			System.out.println(
                   					"Status: " + mahasiswaDicari.cekKelulusan()
                   					);

                   			System.out.println(
                   					"Predikat: " + mahasiswaDicari.hitungPredikat()
                   					);

                   		} else {

                   			System.out.println("Mahasiswa tidak ditemukan!");
                   		}

                   		break;
}




                    case 0:
                        System.out.println("Program selesai.");
                        break;

                    default:
                        System.out.println("Pilihan tidak tersedia!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Masukkan pilihan berupa angka!");
            }
        }

        input.close();
    }
}
