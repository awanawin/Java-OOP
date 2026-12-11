public class Lingkaran extends BangunDatar {
    private double r;

    public void setR(double r) {
        this.r = r;
    }

    public double getR() {
        return r;
    }

    // Perbaikan rumus dari laporan asli (sebelumnya 0.5 * Math.PI * r)
    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}
