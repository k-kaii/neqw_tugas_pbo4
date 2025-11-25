
package prakpertemuan7;

class PersegiPanjang {
    int keliling(int p, int l) {
        return 2 * (p + l);
    }
}

public class Main2 {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang();
        System.out.println("Keliling = " + pp.keliling(10, 5));
    }
}