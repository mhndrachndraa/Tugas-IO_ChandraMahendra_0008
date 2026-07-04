public class Mahasiswa extends Anggota {
    public Mahasiswa(String nama, String id){
        super(nama, id, "Mahasiswa");
    }

    @Override
    public String getKodeJenis() {
        return "Mahasiswa";
    }
}
