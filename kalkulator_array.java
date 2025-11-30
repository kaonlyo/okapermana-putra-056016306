import java.util.Scanner;

public class program {

    public static void main(String[] args) {
        
        long[] gajihpokok = {5000000, 6500000, 9500000};
        double[] persenan = {0.30, 0.32, 0.34, 0.36, 0.38};

        Scanner input = new Scanner(System.in);
        
        long gajih = 0;
        double persenangajih = 0.0;
        String golongan;
        int jam;
        long gajih_lembur = 0;
        long total_gajih = 0;


        System.out.println("========== PENGHITUNGAN GAJIH KARYAWAN ==========");

        System.out.println("masukkan golongan anda (A,B,C):");
        golongan = input.nextLine().toUpperCase();

        System.out.println("masukkan jumlah lemburan anda (jam)");
        jam = input.nextInt();

        input.close();

        if (golongan.equals("A")) {
            gajih = gajihpokok[0];
        } else if (golongan.equals("B")) {
            gajih = gajihpokok[1];
        } else if (golongan.equals("C")) {
            gajih = gajihpokok[2];
        } else {
            System.err.println("golongan anda tidak valid");
            return;
        }


        if (jam == 1) {
            persenangajih = persenan[0];
        } else if (jam == 2) {
            persenangajih = persenan[1];
        } else if (jam == 3) {
            persenangajih = persenan[2];
        } else if (jam == 4) {
            persenangajih = persenan[3];
        } else if (jam >= 5) {
            persenangajih = persenan[4];
        } else {
            persenangajih = 0;
        }


        gajih_lembur = (long) (gajih * persenangajih);
        total_gajih = (long) (gajih + gajih_lembur);

        System.out.println("========== RINCIAN GAJIH ANDA ==========");
        System.out.println("golongan                :" + golongan);
        System.out.println("jumlah lembur (jam)     :" + jam);
        System.out.println("gajih pokok             :" + gajih);
        System.out.println("gajih lemburan          :" + gajih_lembur);
        System.out.println("========================================");
        System.out.println("total gajih anda adalah :" + total_gajih);

        
 

    }
}