public class Mahasiswa {
    private String nama;
    private String nim;

    public Mahasiswa(String nama, String nim){
        this.nama = nama;
        this.nim = nim;
    }

    public void belajar(){
        System.out.println(this.nama + " sedang belajar.");
    }

    public String getNama(){
        return this.nama;
    }
}
