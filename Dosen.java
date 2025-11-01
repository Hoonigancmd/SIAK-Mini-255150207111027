import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Dosen {
   private String nama;
   private String nidn;
   private List<Mahasiswa> mahasiswaBimbingan;

   public Dosen(String var1, String var2) {
      this.nama = var1;
      this.nidn = var2;
      this.mahasiswaBimbingan = new ArrayList();
   }

   public void tambahMahasiswaBimbingan(Mahasiswa var1) {
      this.mahasiswaBimbingan.add(var1);
      PrintStream var10000 = System.out;
      String var10001 = var1.getNama();
      var10000.println("Mahasiswa " + var10001 + " berhasil menjadi bimbingan " + this.nama);
   }

   public void lihatDaftarBimbingan() {
      System.out.println("--- Daftar Bimbingan Dosen " + this.nama + " ---");

      for(int var1 = 0; var1 < this.mahasiswaBimbingan.size(); ++var1) {
         Mahasiswa var2 = (Mahasiswa)this.mahasiswaBimbingan.get(var1);
         System.out.println(var1 + 1 + ". " + var2.getNama() + " - " + var2.getNim());
      }

   }

   public String getNama() {
      return this.nama;
   }

   public String getNidn() {
      return this.nidn;
   }

   public List<Mahasiswa> getMahasiswaBimbingan() {
      return this.mahasiswaBimbingan;
   }
}
