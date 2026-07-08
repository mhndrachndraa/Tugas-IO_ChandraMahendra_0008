public class Dosen extends Anggota{ // abstract class Anggota
    public Dosen(String nama, String id) { // inheritance constructor from Anggota class
        super(nama, id, "Lecturer");
    }
    @Override // override method from Anggota class
    public String getKodeJenis() { // mengembalikan kode jenis
        return "Lecturer";
    }
}
