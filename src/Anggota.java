public class Anggota {
    private String nama;
    private String nim;

    public Anggota(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public void info() {
        System.out.println(nama + " dengan " + nim );
    }
}


