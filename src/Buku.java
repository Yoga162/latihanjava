public class Buku {
    private String judul;
    private String penulis;
    private int tahun;

    //connstructor
    public Buku(String judul, String penulis, int tahun) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
    }

    //getter
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getTahun() {
        return tahun;
    }

    //info
    public void info() {
        System.out.println(judul + " oleh " + penulis + " (" + tahun + ")");
    }
}