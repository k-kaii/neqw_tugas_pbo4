
package prakpertemuan7;

class TebakTanggal {
    int hitung(int bulan, int tanggal) {
        return (bulan * 100) + tanggal;
    }
}

public class Main3 {
    public static void main(String[] args) {
        TebakTanggal t = new TebakTanggal();
        System.out.println("Hasil = " + t.hitung(1, 14));
    }
}