public class Mahasiswa23 {
    private String nim;
    private String nama;
    private String jurusan;
    public Mahasiswa23(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan; }
    @Override
    public String toString() {
        return nim + " - " + nama + " (" + jurusan + ")"; } }