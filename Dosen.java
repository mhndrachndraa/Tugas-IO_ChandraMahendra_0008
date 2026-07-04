public class Dosen extends Anggota{
    public Dosen(String nama, String id) {
        super(nama, id, "Lecturer");
    }
    
    @Override
    public String getKodeJenis() {
        return "Lecturer";
    }
}
