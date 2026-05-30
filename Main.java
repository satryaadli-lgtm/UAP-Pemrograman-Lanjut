import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GoDriveRentalSystem system = new GoDriveRentalSystem();

        while (true) {
            System.out.println("===== MENU GO DRIVE RENTAL SYSTEM =====");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            
            if (!sc.hasNextInt()) {
                System.out.println("[ERROR] Input harus berupa angka!");
                sc.nextLine(); 
                continue;
            }

            int pilihan = sc.nextInt();
            sc.nextLine(); 

            try {
                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                        String jenis = sc.nextLine();
                        System.out.print("Masukkan kode kendaraan: ");
                        String kode = sc.nextLine();
                        System.out.print("Masukkan nama kendaraan: ");
                        String nama = sc.nextLine();
                        System.out.print("Masukkan harga sewa per hari: ");
                        double harga = sc.nextDouble();
                        sc.nextLine();

                        if (jenis.equalsIgnoreCase("mobil")) {
                            System.out.print("Masukkan jumlah kursi: ");
                            int kursi = sc.nextInt();
                            sc.nextLine();
                            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                        } else {
                            System.out.print("Masukkan jenis transmisi: ");
                            String transmisi = sc.nextLine();
                            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                        }
                        break;

                    case 2:
                        system.tampilkanDaftarKendaraan();
                        break;

                    case 3:
                        if (system.isEmpty()) {
                            System.out.println("[ERROR] Daftar kendaraan kosong, tambahkan dulu!");
                            break;
                        }
                        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                        String kodeSewa = sc.nextLine();
                        System.out.print("Masukkan durasi sewa (hari): ");
                        int lama = sc.nextInt();
                        sc.nextLine();
                        system.sewaKendaraan(kodeSewa, lama);
                        break;

                    case 4:
                        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                        String kodeKembali = sc.nextLine();
                        system.kembalikanKendaraan(kodeKembali);
                        break;

                    case 5:
                        System.out.println("Terima kasih telah menggunakan GO DRIVE RENTAL SYSTEM!");
                        sc.close();
                        return;

                    default:
                        System.out.println("[ERROR] Pilihan tidak valid!");
                }
            } catch (KendaraanTidakTersediaException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] Terjadi kesalahan: " + e.getMessage());
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GoDriveRentalSystem system = new GoDriveRentalSystem();

        while (true) {
            System.out.println("===== MENU GO DRIVE RENTAL SYSTEM =====");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

           
            if (!sc.hasNextInt()) {
                System.out.println("[ERROR] Input harus berupa angka!");
                sc.nextLine(); 
                continue;
            }

            int pilihan = sc.nextInt();
            sc.nextLine(); 
            try {
                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                        String jenis = sc.nextLine();
                        System.out.print("Masukkan kode kendaraan: ");
                        String kode = sc.nextLine();
                        System.out.print("Masukkan nama kendaraan: ");
                        String nama = sc.nextLine();
                        System.out.print("Masukkan harga sewa per hari: ");
                        double harga = sc.nextDouble();
                        sc.nextLine();

                        if (jenis.equalsIgnoreCase("mobil")) {
                            System.out.print("Masukkan jumlah kursi: ");
                            int kursi = sc.nextInt();
                            sc.nextLine();
                            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                        } else {
                            System.out.print("Masukkan jenis transmisi: ");
                            String transmisi = sc.nextLine();
                            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                        }
                        break;

                    case 2:
                        system.tampilkanDaftarKendaraan();
                        break;

                    case 3:
                        if (system.isEmpty()) {
                            System.out.println("[ERROR] Daftar kendaraan kosong, tambahkan dulu!");
                            break;
                        }
                        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                        String kodeSewa = sc.nextLine();
                        System.out.print("Masukkan durasi sewa (hari): ");
                        int lama = sc.nextInt();
                        sc.nextLine();
                        system.sewaKendaraan(kodeSewa, lama);
                        break;

                    case 4:
                        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                        String kodeKembali = sc.nextLine();
                        system.kembalikanKendaraan(kodeKembali);
                        break;

                    case 5:
                        System.out.println("Terima kasih telah menggunakan GO DRIVE RENTAL SYSTEM!");
                        sc.close();
                        return;

                    default:
                        System.out.println("[ERROR] Pilihan tidak valid!");
                }
            } catch (KendaraanTidakTersediaException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] Terjadi kesalahan: " + e.getMessage());
            }
        }
    }
}
