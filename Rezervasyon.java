
public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir null olamaz.");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda null olamaz.");
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException(
                    "Kişi sayısı en az 1 olmalı ve oda kapasitesini (" + oda.getKapasite() + ") aşmamalıdır."
            );
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayısı 1 ile 30 arasında olmalıdır.");
        }

        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public double toplamUcret() {
        double toplam = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            toplam *= 0.90;
        }
        return toplam;
    }

    public void ozetYazdir() {
        System.out.println("Rezervasyon Özeti:");
        System.out.println("Misafir: " + misafir.tamAd());
        System.out.println("Oda Numarası: " + oda.getOdaNumarasi());
        System.out.println("Gece Sayısı: " + geceSayisi);
        System.out.println("Toplam Ücret: " + toplamUcret());
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }
}
