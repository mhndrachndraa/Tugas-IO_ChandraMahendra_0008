import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        List<Anggota> daftarAsal = new ArrayList<>(); // agregasi dari class Anggota 
        daftarAsal.add(new Mahasiswa("Rangga", "M001")); // tambahkan objek Mahasiswa ke daftarAsal
        daftarAsal.add(new Dosen("Dr. Budi", "D102")); // tambahkan objek Dosen ke daftarAsal
        daftarAsal.add(new Karyawan("Siti Aminah", "K203")); // tambahkan objek Karyawan ke daftarAsal

        AnggotaFileIO.simpanAnggota(daftarAsal, "data_anggota.txt"); // simpan data anggota ke file "data_anggota.txt"
    }
}