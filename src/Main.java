//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //buku1
        Buku b1 = new Buku("Pemrograman java", "Budi", 2020);
        Buku b2 = new Buku("Algoritma", "Yogz", 2020);

        //anggota
        Anggota anggota1 = new Anggota("Yoga", "2415323048");
        Anggota anggota2 = new Anggota("Jeri", "2415323089");

        Peminjaman peminjaman1 = new Peminjaman(anggota1, b1);
        Peminjaman peminjaman2 = new Peminjaman(anggota2, b2);

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Daftar Buku :");
        b1.info();
        b2.info();

        System.out.println("Daftar Anggota :");
        anggota1.info();
        anggota2.info();

        System.out.println("Daftar Peminjaman :");
        peminjaman1.info();
        peminjaman2.info();


    }
}