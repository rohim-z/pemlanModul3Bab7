public class Main {
    public static void main (String[] args) {
        Kue[] daftarKue =  new Kue[20];

        daftarKue[0] = new KuePesanan("Brownies", 20000, 1.5);
        daftarKue[1] = new KueJadi("Donat", 5000, 6);
        daftarKue[2] = new KuePesanan("Lapis", 25000, 2);
        daftarKue[3] = new KueJadi("Kue Cubit", 3000, 10);
        daftarKue[4] = new KuePesanan("Bolu", 18000, 1.2);
        daftarKue[5] = new KueJadi("Onde-onde", 4000, 8);
        daftarKue[6] = new KuePesanan("Tart", 500000, 4);
        daftarKue[7] = new KueJadi("Pastel", 3500, 12);
        daftarKue[8] = new KuePesanan("Klepon", 15000, 2.5);
        daftarKue[9] = new KueJadi("Risoles", 4000, 10);
        daftarKue[10] = new KuePesanan("Nastar", 30000, 1.8);
        daftarKue[11] = new KueJadi("Putu Ayu", 2500, 15);
        daftarKue[12] = new KuePesanan("Serabi", 12000, 2);
        daftarKue[13] = new KueJadi("Lemper", 4500, 9);
        daftarKue[14] = new KuePesanan("Cheesecake", 50000, 2.5);
        daftarKue[15] = new KueJadi("Martabak Mini", 6000, 7);
        daftarKue[16] = new KuePesanan("Pie Buah", 35000, 1.1);
        daftarKue[17] = new KueJadi("Bika Ambon", 7000, 5);
        daftarKue[18] = new KuePesanan("Puding", 10000, 3);
        daftarKue[19] = new KueJadi("Kastengel", 8000, 4);

        double totalHargaKuePesanan = 0;
        double totalBeratKuePesanan = 0;

        double totalHargaKueJadi = 0;
        double totalJumlahKueJadi = 0;
        

        System.out.println("=== KUE PESANAN ===");
        for (int i = 0; i < daftarKue.length; i++) {
            if (daftarKue[i] instanceof KuePesanan) {
                KuePesanan kp = (KuePesanan) daftarKue[i];
                totalHargaKuePesanan += kp.hitungHarga();
                totalBeratKuePesanan += kp.getBerat();
                System.out.println(daftarKue[i]);
            }
        }

        System.out.println();

        System.out.println("=== KUE JADI ===");
        for (int i = 0; i < daftarKue.length; i++) {
            if (daftarKue[i] instanceof KueJadi) {
                KueJadi kj = (KueJadi) daftarKue[i];
                totalHargaKueJadi += kj.hitungHarga();
                totalJumlahKueJadi += kj.getJumlah();
                System.out.println(daftarKue[i]);
            }
        }

        Kue kueTermahal = daftarKue[0];
        for (int i = 0; i < daftarKue.length; i++) {
            if (daftarKue[i].hitungHarga() > kueTermahal.hitungHarga()){
                kueTermahal = daftarKue[i];
            }
        }

        System.out.println();

        System.out.println("=== INFORMASI SEMUA KUE ===");
        System.out.println("Total Harga Semua Kue: " + (totalHargaKuePesanan + totalHargaKueJadi));
        System.out.println("Total Harga Kue Pesanan: " + totalHargaKuePesanan);
        System.out.println("Total Berat Kue Pesanan: " + totalBeratKuePesanan);
        System.out.println("Total Harga Kue Jadi: " + totalHargaKueJadi);
        System.out.println("Total Jumlah Kue Jadi: " + totalJumlahKueJadi);
        System.out.println("Kue dengan Harga Termahal: " + kueTermahal.toString());

    }
}