public abstract class Anggota {
    private String nama;
    private String id; 
    private String jenis;

    public Anggota(String nama, String id, String jenis){
        this.nama = nama;
        this.id = id;
        this.jenis = jenis;
    }
    public String getNama(){
        return nama;
    }
    public String getId(){
        return id;
    }
    public String getJenis(){
        return jenis;
    }
    public String getSimpanAnggota(){
        return nama;
    }
    public abstract String getKodeJenis();
}
