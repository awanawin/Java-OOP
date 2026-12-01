package projek3matkul;

public class AbsensiAlgorithm {

    public static boolean validNIP(long nip) {
        return String.valueOf(nip).length() == 11;
    }

    public static boolean validTelp(long telp) {
        return String.valueOf(telp).length() >= 10;
    }
}
