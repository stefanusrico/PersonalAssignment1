import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // SOAL 1: Buat 5 objek Mahasiswa dan simpan ke array
        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi Pratama",  "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso",  "2440002", "Sistem Informasi",   3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono","2440004", "Teknik Industri",    3.00);
        daftar[4] = new Mahasiswa("Bulan Suci",    "2440005", "Akuntansi",          3.20);

        // Tampilkan semua data mahasiswa menggunakan loop (Soal 1)
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println(); // baris kosong antar mahasiswa
        }

        // SOAL 2: Update IPK via input pengguna
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = scanner.nextLine().trim();

        // Cari mahasiswa berdasarkan NIM
        Mahasiswa targetUpdate = null;
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nimCari)) {
                targetUpdate = m;
                break;
            }
        }

        if (targetUpdate != null) {
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = scanner.nextDouble();
            scanner.nextLine();

            // updateIpk juga mencetak info dan status (Soal 2)
            targetUpdate.updateIpk(ipkBaru);
        } else {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        }

        // SOAL 3: Tampilkan semua mahasiswa dengan predikat akademik
        System.out.println();
        System.out.println("=== Data Mahasiswa dengan Predikat Akademik ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfoLengkap();
            System.out.println();
        }

        scanner.close();
    }
}