import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        List<Anggota> daftarAsal = new ArrayList<>();
        daftarAsal.add(new MahasisSwa("Rangga", "M001")); 
        daftarAsal.add(new Dosen("Dr. Budi", "D102"));     
        daftarAsal.add(new Karyawan("Siti Aminah", "K203")); 

        AnggotaFileIO.simpanAnggota(daftarAsal, "data_anggota_baru.txt");
    }
}