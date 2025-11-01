public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      Dosen var1 = new Dosen("Dr. Budi", "112233");
      Mahasiswa var2 = new Mahasiswa("Ani", "2024001");
      Mahasiswa var3 = new Mahasiswa("Tono", "2024002");
      System.out.println("\n=== DEMO SPRINT 1 ===");
      System.out.println("\n*Skenario 1: Dosen Menambah Bimbingan*");
      var1.tambahMahasiswaBimbingan(var2);
      var1.tambahMahasiswaBimbingan(var3);
      System.out.println("\n*Skenario 2: Mahasiswa Mencatat & Melihat Pembimbing*");
      var2.setDosenPembimbing(var1);
      var3.setDosenPembimbing(var1);
      System.out.println("\n=== HASIL AKHIR ===");
      var1.lihatDaftarBimbingan();
      var2.lihatDosenPembimbing();
      var3.lihatDosenPembimbing();
   }
}

