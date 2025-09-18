public class Peminjaman {
    private Anggota anggota;
    private Buku buku;

    public Peminjaman (Anggota ag, Buku bk) {
        this.anggota = ag;
        this.buku = bk;
    }

    public void info() {
        System.out.println(anggota.getNim() + " nama : " + anggota.getNama() + " buku: " + buku.getJudul() );
    }

}
