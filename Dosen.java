import java.util.ArrayList;
import java.util.List;
public class Dosen {
    private String nama;
    private String nidn;
    private List<Mahasiswa> mahasiswaBimbingan;

    public Dosen(String nama, String nidn){
        this.nama = nama;
        this.nidn = nidn;
        this.mahasiswaBimbingan = new ArrayList<>();
    }
    public void tambahMahasiswaBimbingan(Mahasiswa mhs){
        this.mahasiswaBimbingan.add(mhs);
        System.out.println(mhs.getNama()+ " berhasil ditambahkan ke bimbingan "+ this.nama);
    }

    public void lihatDaftarBimbingan(){
        System.out.println("Daftar Mahasiswa Bimbingan" + this.nama + ":");
        for (Mahasiswa mhs : this.mahasiswaBimbingan){
            System.out.println("- " + mhs.getNama());
        }
    }
}
