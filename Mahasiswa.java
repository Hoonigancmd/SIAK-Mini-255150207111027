public class Mahasiswa {
   private String nama;
   private String nim;
   private Dosen pembimbing;

   public Mahasiswa(String var1, String var2) {
      this.nama = var1;
      this.nim = var2;
   }

   public void setDosenPembimbing(Dosen var1) {
      this.pembimbing = var1;
   }

   public void lihatDosenPembimbing() {
      if (this.pembimbing != null) {
         String var10001 = this.nama;
         System.out.println("INFO: Dosen pembimbing " + var10001 + " adalah " + this.pembimbing.getNama());
      } else {
         System.out.println("INFO: " + this.nama + " belum memiliki dosen pembimbing.");
      }

   }

   public String getNama() {
      return this.nama;
   }

   public String getNim() {
      return this.nim;
   }

   public Dosen getPembimbing() {
      return this.pembimbing;
   }
}
