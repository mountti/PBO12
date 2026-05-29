package PBO12;
import java.io.*;
import java.util.Scanner;

public class Main {

    static final String FILE_NAME = "users.txt";
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {

            System.out.println("=== MENU UTAMA ===");
            System.out.println("1. Registrasi");
            System.out.println("2. Login");
            System.out.println("3. Tampilkan Seluruh Daftar Pengguna");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu [1-4]: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    registrasi();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    tampilkanPengguna();
                    break;

                case 4:
                    System.out.println("Program selesai. Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak valid.\n");
            }

        } while (pilihan != 4);
    }

    // ================= REGISTRASI =================

    public static void registrasi() {

        System.out.println("=== MENU REGISTRASI ===");

        String username;
        String password;
        String role;

        // Input username
        do {

            System.out.print("Masukkan username : ");
            username = input.nextLine();

            if (username.isEmpty()) {
                System.out.println("Username dan password tidak boleh kosong.");
            }

        } while (username.isEmpty());

        // Input password
        do {

            System.out.print("Masukkan password : ");
            password = input.nextLine();

            if (password.isEmpty()) {
                System.out.println("Username dan password tidak boleh kosong.");
            }

        } while (password.isEmpty());

        // Input role
        while (true) {

            System.out.print("Masukkan role (admin/seller/buyer): ");
            role = input.nextLine();

            if (role.equalsIgnoreCase("admin") ||
                role.equalsIgnoreCase("seller") ||
                role.equalsIgnoreCase("buyer")) {

                break;

            } else {

                System.out.println("Role tidak valid. Hanya admin, seller, atau buyer yang diperbolehkan.");
            }
        }

        // Cek username
        if (cekUsername(username)) {

            System.out.println("Registrasi gagal. Username sudah terdaftar. Gunakan lainnya.\n");

        } else {

            try {

                FileWriter fw = new FileWriter(FILE_NAME, true);

                fw.write(username + ";" + password + ";" + role + "\n");

                fw.close();

                System.out.println("Registrasi berhasil! Selamat, registrasi berhasil!\n");

            } catch (IOException e) {

                System.out.println("Terjadi kesalahan saat menyimpan data.");
            }
        }
    }

    // ================= LOGIN =================

    public static void login() {

        System.out.println("=== MENU LOGIN ===");

        System.out.print("Masukkan username : ");
        String username = input.nextLine();

        System.out.print("Masukkan password : ");
        String password = input.nextLine();

        boolean ditemukan = false;

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                System.out.println("Login gagal. Username atau password salah.\n");
                return;
            }

            Scanner baca = new Scanner(file);

            while (baca.hasNextLine()) {

                String data = baca.nextLine();

                String[] bagian = data.split(";");

                // Pastikan format benar
                if (bagian.length >= 3) {

                    String userFile = bagian[0];
                    String passFile = bagian[1];
                    String roleFile = bagian[2];

                    if (username.equals(userFile) &&
                        password.equals(passFile)) {

                        ditemukan = true;

                        System.out.println("Login berhasil.");

                        if (roleFile.equalsIgnoreCase("admin")) {

                            System.out.println("Selamat datang di dashboard Admin\n");

                        } else if (roleFile.equalsIgnoreCase("seller")) {

                            System.out.println("Selamat datang di dashboard Seller\n");

                        } else if (roleFile.equalsIgnoreCase("buyer")) {

                            System.out.println("Selamat datang di dashboard Buyer\n");
                        }

                        break;
                    }
                }
            }

            baca.close();

            if (!ditemukan) {

                System.out.println("Login gagal. Username atau password salah.\n");
            }

        } catch (FileNotFoundException e) {

            System.out.println("File tidak ditemukan.");
        }
    }

    // ================= TAMPILKAN USER =================

    public static void tampilkanPengguna() {

        System.out.println("=== DAFTAR PENGGUNA TERDAFTAR ===");

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("Belum ada data pengguna.\n");
            return;
        }

        try {

            Scanner baca = new Scanner(file);

            boolean adaData = false;

            System.out.println("Username | Role");
            System.out.println("------------------------");

            while (baca.hasNextLine()) {

                String data = baca.nextLine();

                String[] bagian = data.split(";");

                // Pastikan data lengkap
                if (bagian.length >= 3) {

                    adaData = true;

                    System.out.println(bagian[0] + " | " + bagian[2]);
                }
            }

            baca.close();

            if (!adaData) {

                System.out.println("Belum ada data pengguna.");
            }

            System.out.println();

        } catch (FileNotFoundException e) {

            System.out.println("File tidak ditemukan.");
        }
    }

    // ================= CEK USERNAME =================

    public static boolean cekUsername(String username) {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                return false;
            }

            Scanner baca = new Scanner(file);

            while (baca.hasNextLine()) {

                String data = baca.nextLine();

                String[] bagian = data.split(";");

                if (bagian.length >= 1) {

                    if (username.equals(bagian[0])) {

                        baca.close();
                        return true;
                    }
                }
            }

            baca.close();

        } catch (FileNotFoundException e) {

            System.out.println("File tidak ditemukan.");
        }

        return false;
    }
}