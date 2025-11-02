public class Main {
    public static void main(String[] args) {
        Dosen dosenBudi = new Dosen ("Dr. Budi","12345");

        Mahasiswa mhsAndi = new Mahasiswa("Andi","001");
        Mahasiswa mhsAni = new Mahasiswa("Ani","002");

        dosenBudi.tambahMahasiswaBimbingan(mhsAndi);
        dosenBudi.tambahMahasiswaBimbingan(mhsAni);

        System.out.println("\n---Verifikasi Data---");
        dosenBudi.lihatDaftarBimbingan();
        mhsAndi.belajar();
    }
}
