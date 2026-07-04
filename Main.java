import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        String namaFileTarget = "data_anggota.txt";
        List<Anggota> daftarAsal = new ArrayList<>();
        daftarAsal.add(new Mahasiswa("Rangga", "M001")); 
        daftarAsal.add(new Dosen("Dr. Budi", "D102"));     
        daftarAsal.add(new Karyawan("Siti Aminah", "K203")); 

        AnggotaFileIO.simpanAnggota(daftarAsal, namaFileTarget);
        List<Anggota> daftarHasilBaca = AnggotaFileIO.bacaAnggota(namaFileTarget);
        
        AnggotaFileIO.simpanAnggota(daftarHasilBaca, "data_anggota_baru.txt");
    }
}