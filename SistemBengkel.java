import java.util.ArrayList;
import java.util.List; 
import java.util.Scanner;

// 1. INTERFACE
interface Perawatan {
    void lakukanServis();
}

// 2. ABSTRACT CLASS
abstract class Kendaraan {
    private String merk;
    private String tipe;

    public Kendaraan(String merk, String tipe) {
        this.merk = merk;
        this.tipe = tipe;
    }

    public String getMerk() { return merk; }
    public String getTipe() { return tipe; }

    abstract void tampilkanInfo();
}

// 3. SUBCLASS
class Mobil extends Kendaraan implements Perawatan {
    private String jenisBahanBakar;
    private String jenisKerusakan; // BARU: Menambahkan atribut kerusakan

    public Mobil(String merk, String tipe, String jenisBahanBakar, String jenisKerusakan) {
        super(merk, tipe);
        this.jenisBahanBakar = jenisBahanBakar;
        this.jenisKerusakan = jenisKerusakan; // BARU
    }

    @Override 
    public void tampilkanInfo() {
        System.out.printf("Detail Mobil : %s %s (Bahan Bakar: %s)\n", getMerk(), getTipe(), jenisBahanBakar);
        System.out.println("Kerusakan    : " + jenisKerusakan); // BARU: Menampilkan kerusakan
    }

    @Override
    public void lakukanServis() {
        System.out.println("Status       : Servis sedang berlangsung...");
    }
}

// 4. GENERIC CLASS
class AntreanBengkel<T extends Kendaraan> {
    private List<T> daftarAntrean = new ArrayList<>();

    public void tambahAntrean(T kendaraan) {
        daftarAntrean.add(kendaraan);
    }

    public List<T> getDaftarAntrean() {
        return daftarAntrean;
    }
}

// 5. MAIN CLASS
public class SistemBengkel {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AntreanBengkel<Mobil> antreanMobil = new AntreanBengkel<>();

        System.out.println("=========================================");
        System.out.println("       SISTEM ANTREAN BENGKEL MOBIL      ");
        System.out.println("=========================================\n");

        System.out.print("Masukkan jumlah mobil yang akan daftar servis: ");
        int jumlah = input.nextInt();
        input.nextLine(); 

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nInput Data Mobil ke-" + (i + 1));
            System.out.print("Merk Mobil: ");
            String merk = input.nextLine();
            
            System.out.print("Tipe Mobil: ");
            String tipe = input.nextLine();
            
            System.out.print("Jenis Bahan Bakar: ");
            String bbm = input.nextLine();
            
            System.out.print("Jenis Kerusakan: "); // BARU: Input kerusakan
            String kerusakan = input.nextLine();

            // BARU: Menambahkan parameter kerusakan ke constructor Mobil
            antreanMobil.tambahAntrean(new Mobil(merk, tipe, bbm, kerusakan));
        }

        System.out.println("\n=========================================");
        System.out.println("         DAFTAR PROSES SERVIS           ");
        System.out.println("=========================================");

        int nomorAntrean = 1;
        for (Kendaraan k : antreanMobil.getDaftarAntrean()) {
            System.out.println("Antrean ke-" + nomorAntrean);
            k.tampilkanInfo();
            
            if (k instanceof Perawatan) {
                ((Perawatan) k).lakukanServis();
            }
            System.out.println("-----------------------------------------");
            nomorAntrean++;
        }

        System.out.println("\nSemua antrean telah diproses.");
        input.close();
    }
}