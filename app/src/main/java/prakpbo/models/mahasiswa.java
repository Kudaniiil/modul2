package prakpbo.models;

public class mahasiswa {
    public String nim;
    public String nama;

    public mahasiswa(String nim, String nama) {
    this.nim = nim;
    this.nama = nama;
  }

   public String info() {
    // Mengembalikan gabungan NIM dan Nama
    return this.nim + " - " + this.nama;
}
}
