import java.util.ArrayList;

class KendaraanTidakTersediaException extends Exception {
    public KendaraanTidakTersediaException(String message) {
        super(message);
    }
}

abstract class Kendaraan {
    private String kodeKendaraan;
    private String namaKendaraan;
    private double hargaSewaPerHari;
    private boolean tersedia;

    public Kendaraan(String kode, String nama, double harga) {
        this.kodeKendaraan = kode;
        this.namaKendaraan = nama;
        this.hargaSewaPerHari = harga;
        this.tersedia = true;
    }

    public String getKodeKendaraan() { return kodeKendaraan; }
    public String getNamaKendaraan() { return namaKendaraan; }
    public double getHargaSewaPerHari() { return hargaSewaPerHari; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean status) { this.tersedia = status; }

    public abstract void tampilInfo();
    public abstract double hitungBiayaSewa(int lamaSewa);
}


class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String kode, String nama, double harga, int kursi) {
        super(kode, nama, harga);
        this.jumlahKursi = kursi;
    }

    @Override
    public void tampilInfo() {
        System.out.println("[Mobil] Kode: " + getKodeKendaraan() +
                " | Nama: " + getNamaKendaraan() +
                " | Kursi: " + jumlahKursi +
                " | Tarif: Rp" + getHargaSewaPerHari() + "/Hari" +
                " | Status: " + (isTersedia() ? "Tersedia" : "Disewa"));
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        double total = lamaSewa * getHargaSewaPerHari();
        if (jumlahKursi > 5) {
            total += 50000; // biaya perawatan
        }
        return total;
    }
}


class Motor extends Kendaraan {
    private String jenisTransmisi;

    public Motor(String kode, String nama, double harga, String transmisi) {
        super(kode, nama, harga);
        this.jenisTransmisi = transmisi;
    }

    @Override
    public void tampilInfo() {
        System.out.println("[Motor] Kode: " + getKodeKendaraan() +
                " | Nama: " + getNamaKendaraan() +
                " | Transmisi: " + jenisTransmisi +
                " | Tarif: Rp" + getHargaSewaPerHari() + "/Hari" +
                " | Status: " + (isTersedia() ? "Tersedia" : "Disewa"));
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        double total = lamaSewa * getHargaSewaPerHari();
        if (jenisTransmisi.equalsIgnoreCase("Matic")) {
            total += 10000 * lamaSewa; // biaya asuransi
        }
        return total;
    }
}


class GoDriveRentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
        System.out.println("[INFO] kendaraan berhasil ditambahkan: " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        System.out.println("===== DAFTAR ARMADA GO DRIVE =====");
        for (Kendaraan k : daftarKendaraan) {
            k.tampilInfo();
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                if (!k.isTersedia()) {
                    throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " tidak tersedia!");
                }
                k.setTersedia(false);
                double biaya = k.hitungBiayaSewa(lamaSewa);
                System.out.println("===== TRANSAKSI SEWA GO DRIVE =====");
                System.out.println("Unit Sewa : " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
                System.out.println("Lama Sewa : " + lamaSewa + " hari");
                System.out.println("TOTAL BIAYA : Rp" + biaya);
                return;
            }
        }
        throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " tidak ditemukan!");
    }

    public void kembalikanKendaraan(String kode) throws KendaraanTidakTersediaException {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                if (k.isTersedia()) {
                    throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " sudah tersedia, tidak bisa dikembalikan!");
                }
                k.setTersedia(true);
                System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ") berhasil dikembalikan. Status: Tersedia.");
                return;
            }
        }
        throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " tidak ditemukan!");
    }
}

