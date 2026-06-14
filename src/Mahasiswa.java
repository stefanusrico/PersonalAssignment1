public class Mahasiswa {
    // Menggunakan private untuk penerapan enkapsulasi
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor untuk menginisialisasi data mahasiswa
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Getter & Setter

    public String getNama(){
            return nama;
    }

    public String getNim(){
        return nim;
    }

    public String getJurusan(){
        return jurusan;
    }

    // Getter untuk ipk
    public double getIpk(){
        return ipk;
    }

    // Setter untuk ipk dengan validasi nilai
    public void setIpk(double ipkBaru) {
        if (ipkBaru >= 0.0 && ipkBaru <= 4.0) {
            this.ipk = ipkBaru;
        } else {
            System.out.println("IPK tidak valid! Nilai harus antara 0.00 - 4.00.");
        }
    }

    // Method tampilkanInfo (Soal 1)

    // Menampilkan informasi dasar mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.printf ("IPK     : %.2f%n", ipk);
    }

    // ── Method cekKelulusan (Soal 2)

    // Mengembalikan status kelulusan mahasiswa.
    public String cekKelulusan() {
        return (ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    // ── Method updateIpk (Soal 2)

    // Memperbarui IPK mahasiswa dan menampilkan info + status kelulusan terbaru.
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
        System.out.println("Data berhasil diperbarui!");
        System.out.println("=== Data Mahasiswa ===");
        tampilkanInfo();
        System.out.println("Status  : " + cekKelulusan());
    }

    // ── Method hitungPredikat (Soal 3) ──

    // Menentukan predikat akademik berdasarkan IPK
    public String hitungPredikat() {
        if (ipk >= 3.75) return "Dengan Pujian";
        if (ipk >= 3.50) return "Sangat Memuaskan";
        if (ipk >= 3.00) return "Memuaskan";
        return "Perlu Perbaikan";
    }

    // Menampilkan informasi lengkap termasuk status kelulusan dan predikat (Soal 3)
    public void tampilkanInfoLengkap() {
        tampilkanInfo();
        System.out.println("Status  : " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
    }
}