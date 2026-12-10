public class Oda {
    private final int odaNumarasi;
    private String odaTipi;
    private int kapasite;
    private double geceFiyati;

    public Oda(int odaNumarasi, String odaTipi, int kapasite, double geceFiyati) {
        if (odaNumarasi < 100 || odaNumarasi > 999) {
            throw new IllegalArgumentException("Oda numarası 100 ile 999 arasında olmalıdır");
        }
        if(odaTipi == null || (!odaTipi.equals("Tek") && !odaTipi.equals("Çift") && !odaTipi.equals("Aile"))) {
            throw new IllegalArgumentException("Oda tipi yalnızca \"Tek\", \"Çift\" veya \"Aile\" olabilir.");
        }
        if (kapasite < 1 || kapasite > 6) {
            throw new IllegalArgumentException("Oda kapasitesi 1 ile 6 arasında olmalıdır");
        }
        if (geceFiyati <= 0) {
            throw new IllegalArgumentException("Gece fiyatı pozitif bir değer olmalıdır");
        }

        this.odaNumarasi = odaNumarasi;
        this.odaTipi = odaTipi;
        this.kapasite = kapasite;
        this.geceFiyati = geceFiyati;
    }
    public void fiyatGuncelle(double yuzde) {
        double yeniFiyat = geceFiyati * (1 + yuzde / 100.0);
        if (yeniFiyat <= 0) {
            throw new IllegalArgumentException("Yeni fiyat sıfır veya daha küçük olamaz.");
        }
        this.geceFiyati = yeniFiyat;
    }
    public void bilgiYazdir() {
        System.out.print("Oda Numarası: " + odaNumarasi);
        System.out.print(" Oda Tipi: " + odaTipi);
        System.out.print(" Kapasite: " + kapasite);
        System.out.println(" Gece Fiyatı: " + geceFiyati);
    }

    public int getOdaNumarasi() {
        return odaNumarasi;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public int getKapasite() {
        return kapasite;
    }

    public double getGeceFiyati() {
        return geceFiyati;
    }
}
