import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*
 * PlaylistOOP.java
 * COSC6025 - Data Structures and Algorithm Analysis
 * Sistem Manajemen Playlist Musik
 * Implementasi Array Statis + OOP
 *
 * Fitur:
 * - Tampilkan semua lagu
 * - Tambah lagu baru
 * - Hapus lagu berdasarkan judul
 * - Cari lagu berdasarkan judul
 * - Urutkan lagu berdasarkan durasi
 *
 * Catatan:
 * - Menggunakan array statis dengan kapasitas maksimum 10 lagu
 * - Pencarian menggunakan linear search
 * - Penghapusan menggeser elemen array agar rapat
 */

public class PlaylistOOP {

    // Method utama untuk menjalankan program
    public static void main(String[] args) {
        tampilkanIdentitasProgram();

        Scanner sc = new Scanner(System.in);
        PlaylistArray playlist = new PlaylistArray();

        // Data awal contoh
        playlist.tambahLagu("Fix You", "Coldplay", 4.55);
        playlist.tambahLagu("Bohemian Rhapsody", "Queen", 5.55);

        boolean jalan = true;
        while (jalan) {
            System.out.println("\n=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan lagu berdasarkan durasi");
            System.out.println("0. Keluar");
            System.out.print("Input: ");

            int pilih = bacaInt(sc);

            switch (pilih) {
                case 1:
                    playlist.tampilkanSemuaLagu();
                    break;
                case 2:
                    tambahLaguBaru(sc, playlist);
                    break;
                case 3:
                    hapusLagu(sc, playlist);
                    break;
                case 4:
                    cariLagu(sc, playlist);
                    break;
                case 5:
                    System.out.println("\nSebelum diurutkan:");
                    playlist.tampilkanSemuaLagu();

                    playlist.urutkanLaguBerdasarkanDurasi();

                    System.out.println("\nSesudah diurutkan (ascending berdasarkan durasi):");
                    playlist.tampilkanSemuaLagu();
                    break;


                case 0:
                    jalan = false;
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        sc.close();
    }

    // Menampilkan identitas program
    private static void tampilkanIdentitasProgram() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        System.out.println("============================================================");
        System.out.println("        SISTEM MANAJEMEN PLAYLIST MUSIK (OOP)");
        System.out.println("        COSC6025 - Data Structures and Algorithm Analysis");
        System.out.println("------------------------------------------------------------");
        System.out.println("Versi Program : 2.0");
        System.out.println("Tanggal       : " + today.format(fmt));
        System.out.println("------------------------------------------------------------");
        System.out.println("IDENTITAS KELOMPOK");
        System.out.println("1. Jimmy Sepriansyah ................ 2902706364");
        System.out.println("2. Muhammad Rizki Kurnia Putra ...... 2401968362");
        System.out.println("3. Charys Sonnia Indriyana .......... 2902728251");
        System.out.println("4. Shafa Alifia Salsabila Nurul Ichsan 2902697233");
        System.out.println("5. Anita ............................ 2902734600");
        System.out.println("============================================================");
    }

    // fungsi untuk memproses input dan penambahan lagu baru
    private static void tambahLaguBaru(Scanner sc, PlaylistArray playlist) {
        System.out.print("Judul: ");
        String judul = sc.nextLine().trim();

        System.out.print("Artis: ");
        String artis = sc.nextLine().trim();

        System.out.print("Durasi (contoh 3.50): ");
        double durasi = bacaDouble(sc);

        playlist.tambahLagu(judul, artis, durasi);
    }

    // fungsi untuk menjalankan penghapusan lagu
    private static void hapusLagu(Scanner sc, PlaylistArray playlist) {
        System.out.print("Masukkan judul lagu yang akan dihapus: ");
        String judul = sc.nextLine().trim();
        playlist.hapusLagu(judul);
    }

    // fungsi untuk pencarian lagu
    private static void cariLagu(Scanner sc, PlaylistArray playlist) {
        System.out.print("Masukkan judul lagu yang dicari: ");
        String judul = sc.nextLine().trim();
        playlist.cariLagu(judul);
    }

    // membaca input integer dengan validasi
    private static int bacaInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Input harus angka. Coba lagi: ");
            }
        }
    }

    // membaca input double dengan validasi
    private static double bacaDouble(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Input harus angka desimal. Coba lagi: ");
            }
        }
    }
}

// Class Lagu untuk menyimpan data lagu
class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    // Constructor
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter judul
    public String getJudul() {
        return judul;
    }

    // Getter artis
    public String getArtis() {
        return artis;
    }

    // Getter durasi
    public double getDurasi() {
        return durasi;
    }

    // menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %.2f menit%n", durasi);
    }
}

// Class PlaylistArray untuk mengelola playlist
class PlaylistArray {
    private Lagu[] playlist;
    private int jumlahLagu;
    private static final int MAX_LAGU = 10;

    // Constructor untuk inisialisasi array statis
    public PlaylistArray() {
        playlist = new Lagu[MAX_LAGU];
        jumlahLagu = 0;
    }

    // menampilkan semua lagu (traversal)
    public void tampilkanSemuaLagu() {
        System.out.println("\n=== DAFTAR SEMUA LAGU ===");

        if (jumlahLagu == 0) {
            System.out.println("(Kosong)");
            return;
        }

        for (int i = 0; i < jumlahLagu; i++) {
            System.out.printf("%d) %s - %s (%.2f menit)%n",
                    i + 1,
                    playlist[i].getJudul(),
                    playlist[i].getArtis(),
                    playlist[i].getDurasi());
        }
    }

    // menambah lagu baru (insertion)
    public void tambahLagu(String judul, String artis, double durasi) {
        if (jumlahLagu >= MAX_LAGU) {
            System.out.println("Playlist penuh. Tidak bisa menambah lagu.");
            return;
        }

        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++;
        System.out.println("Lagu berhasil ditambahkan.");
    }

    // menghapus lagu berdasarkan judul (deletion)
    public void hapusLagu(String judul) {
        int indeks = linearSearch(judul);

        if (indeks == -1) {
            System.out.println("Lagu tidak ditemukan.");
            return;
        }

        for (int i = indeks; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;
        System.out.println("Lagu berhasil dihapus.");
    }

    // mencari lagu berdasarkan judul (searching)
    public void cariLagu(String judul) {
        int indeks = linearSearch(judul);

        System.out.println("\n=== HASIL PENCARIAN ===");
        if (indeks == -1) {
            System.out.println("Lagu tidak ditemukan.");
        } else {
            playlist[indeks].tampilkanInfo();
        }
    }

    // mengurutkan lagu berdasarkan durasi (sorting)
    public void urutkanLaguBerdasarkanDurasi() {
        for (int i = 0; i < jumlahLagu - 1; i++) {
            for (int j = 0; j < jumlahLagu - 1 - i; j++) {
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {
                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }
    }

    // Fungsi bantu linear search
    private int linearSearch(String keyword) {
        if (keyword == null) return -1;

        String k = keyword.trim().toLowerCase();
        if (k.isEmpty()) return -1;

        for (int i = 0; i < jumlahLagu; i++) {
            String judul = playlist[i].getJudul();
            if (judul != null && judul.toLowerCase().contains(k)) {
                return i;
            }
        }

        return -1;
    }
}
