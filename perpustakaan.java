
import java.util.Scanner;

public class perpustakaan {

    static Scanner input = new Scanner(System.in);

    // VARIABEL DAN ARRAY
    static String[] judul = new String[10];
    static String[] penulis = new String[10];
    static String[] status = new String[10];
    static int[] stok = new int[10];

    static int jumlah = 0;

    // 1. TAMBAH BUKU
    static void tambah() {
        if (jumlah < 10) {
            System.out.print("Masukkan judul: ");
            judul[jumlah] = input.nextLine();

            System.out.print("Masukkan penulis: ");
            penulis[jumlah] = input.nextLine();

            System.out.print("Masukkan stok buku: ");
            stok[jumlah] = input.nextInt();
            input.nextLine();

            status[jumlah] = "Tersedia";

            jumlah++;

            System.out.println("Buku berhasil ditambahkan!");
        } else {
            System.out.println("Penyimpanan penuh!");
        }
    }

    // 2. TAMPILKAN BUKU
    static void tampil() {
        if (jumlah == 0) {
            System.out.println("Belum ada buku!");
        } else {
            for (int i = 0; i < jumlah; i++) {
                System.out.println("Judul: " + judul[i]);
                System.out.println("Penulis: " + penulis[i]);
                System.out.println("Stok: " + stok[i]);
                System.out.println("Status: " + status[i]);
            }
        }
    }

    // MENCARI BUKU
    static int cari() {
        System.out.print("Masukkan judul buku: ");
        String judulCari = input.nextLine();

        for (int i = 0; i < jumlah; i++) {
            if (judul[i].equals(judulCari)) {
                return i;
            }
        }
        return -1;
    }

    // 3. UBAH BUKU
    static void ubah() {
        int i = cari();

        if (i == -1) {
            System.out.println("Buku tidak ditemukan!");
        } else {
            System.out.print("Judul baru: ");
            judul[i] = input.nextLine();

            System.out.print("Penulis baru: ");
            penulis[i] = input.nextLine();

            System.out.print("Stok baru: ");
            stok[i] = input.nextInt();
            input.nextLine();

            System.out.println("Data berhasil diubah!");
        }
    }

    // 4. HAPUS BUKU
    static void hapus() {
        int i = cari();

        if (i == -1) {
            System.out.println("Buku tidak ditemukan!");
        } else if (stok[i] == 0) {
            System.out.println("Buku masih dipinjam!");
        } else {
            for (int j = i; j < jumlah - 1; j++) {
                judul[j] = judul[j + 1];
                penulis[j] = penulis[j + 1];
                status[j] = status[j + 1];
                stok[j] = stok[j + 1];
            }

            jumlah--;
            System.out.println("Buku berhasil dihapus!");
        }
    }

    // 5. PEMINJAMAN BUKU
    static void pinjam() {
        int i = cari();

        if (i == -1) {
            System.out.println("Buku tidak ditemukan!");
        } else if (stok[i] <= 0) {
            System.out.println("Stok buku habis!");
        } else {
            stok[i]--;

            if (stok[i] == 0) {
                status[i] = "Dipinjam";
            }

            System.out.println("Peminjaman berhasil!");
            System.out.println("");
            System.out.println("Sisa stok: " + stok[i]);
                System.out.println("Judul: " + judul[i]);
                System.out.println("Penulis: " + penulis[i]);
                System.out.println("Stok: " + stok[i]);
                System.out.println("Status: " + status[i]);
        }
    }

    // 6. PENGEMBALIAN BUKU
    static void kembali() {
        int i = cari();

        if (i == -1) {
            System.out.println("Buku tidak ditemukan!");
        } else {
            stok[i]++;

            status[i] = "Tersedia";

            System.out.println("Buku berhasil dikembalikan!");
            System.out.println("Stok sekarang: " + stok[i]);
        }
    }

    // PROGRAM UTAMA
    public static void main(String[] args) {

         String username, password;

    System.out.println("========================");
    System.out.println("  LOGIN PERPUSTAKAAN");
    System.out.println("========================");

    System.out.print("Email: ");
    username = input.nextLine();

    System.out.print("Password: ");
    password = input.nextLine();

    if (username.equals("admin") && password.equals("123")) {

        System.out.println("\nLogin Berhasil!");

         // DATA BUKU AWAL
    judul[0] = "Doraemon";
    penulis[0] = "Fujiko F. Fujio";
    stok[0] = 5;
    status[0] = "Tersedia";

    jumlah = 1;

        int pilih;

        do {
            System.out.println("\n========================");
            System.out.println("   PERPUSTAKAAN MINI");
            System.out.println("========================");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Ubah Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Peminjaman Buku");
            System.out.println("6. Pengembalian Buku");
            System.out.println("7. Keluar");

            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tambah();
                    break;
                case 2:
                    tampil();
                    break;
                case 3:
                    ubah();
                    break;
                case 4:
                    hapus();
                    break;
                case 5:
                    pinjam();
                    break;
                case 6:
                    kembali();
                    break;
                case 7:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilih != 7);

     } else {
        System.out.println("Username atau Password Salah!");
    }
}
}
