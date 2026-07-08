public abstract class Anggota {
    private String nama; // encapsulation String nama
    private String id; // encapsulation String id
    private String jenis; // encapsulation String jenis

    public Anggota(String nama, String id, String jenis){ // constructor with parameters
        this.nama = nama; // menambahkan nilai parameter nama
        this.id = id;// menambahkan nilai parameter id
        this.jenis = jenis; // menambahkan nilai parameter jenis
    }
    public String getNama(){ // method getter for nama
        return nama;
    }
    public String getId(){ // method getter for id
        return id;
    }
    public String getJenis(){ // method getter for jenis
        return jenis;
    }
    public String getSimpanAnggota(){ // methode simpanAnggota to return nama
        return nama;
    }
    public abstract String getKodeJenis(); // mengembalikan kode jenis 
}
