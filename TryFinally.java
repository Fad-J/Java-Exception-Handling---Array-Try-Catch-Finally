public class TryFinally {
    public static void main(String[] args) {
        
        String[] nama = new String[2];
        nama[0] = "Adam";
        nama[1] = "Firman";

        try {
            // Sengaja akses indeks ke-2 yang tidak ada
            System.out.println(nama[2]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Akses array ke indeks yang salah");
            
        } finally {
            // Blok ini SELALU dijalankan
            for (int i = 0; i < nama.length; i++) {
                System.out.println(nama[i]);
            }
            System.out.println("Finally berjalan");
        }
        
    }
}
