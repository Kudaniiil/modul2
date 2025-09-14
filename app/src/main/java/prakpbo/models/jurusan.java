package prakpbo.models;

public class jurusan {
    public String kode;
    public String nama;

    public jurusan(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    public String info() {
        return kode + " - " + nama;
    }

}
