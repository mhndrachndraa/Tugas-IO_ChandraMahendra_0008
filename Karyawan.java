public class Karyawan extends Anggota {
    public Karyawan(String nama, String id){
        super(nama, id, "Pekerja");
    }

    @Override
    public String getKodeJenis() {
        return "Pekerja";
    }
}
