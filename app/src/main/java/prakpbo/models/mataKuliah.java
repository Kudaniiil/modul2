package prakpbo.models;

public class mataKuliah {

    public String kode;
    public String nama;
    public int sks;

    public mataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public String info() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }

}