public class Karyawan extends Anggota { // abstract class Anggota 
    public Karyawan(String nama, String id){
        super(nama, id, "Pekerja"); // inharitance constructor from Anggota class
    }
    @Override // override method from Anggota class
    public String getKodeJenis() { // mengembalikan kode jenis
        return "Pekerja";
    }
}
