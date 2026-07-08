public class Mahasiswa extends Anggota { // abstract class Anggota
    public Mahasiswa(String nama, String id){ // inheritance constructor from Anggota class
        super(nama, id, "Mahasiswa");
    }
    @Override //override method from Anggota class
    public String getKodeJenis() { // mengembalikan kode jenis
        return "Mahasiswa";
    }
}
