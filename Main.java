
public class Main {
    public static void main(String[] args) {
       System.out.println("BPR217 Ödev 1 | Mert Özçelik | 250053409");

        Oda oda101 = new Oda(101, "Tek", 1, 1500.0);
        Oda oda204 = new Oda(204, "Çift", 3, 2500.0);
        Oda oda305 = new Oda(305, "Aile", 5, 4000.0);
        Oda oda131 = new Oda(131, "Aile", 6, 2000.0);

        Misafir misafir1 = new Misafir("Yaşar", "Güngöremedi", "05321112233");
        Misafir misafir2 = new Misafir("Mert", "Kulik", "5449876543");

        Rezervasyon rez1 = new Rezervasyon(misafir1, oda204, 2, 3);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda204, 2, 8);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda305, 4, 5);
        Rezervasyon rez4 = new Rezervasyon(misafir2, oda131, 6, 30);

        System.out.println("\n--- Rezervasyon Özetleri (Fiyat Güncellemesi Öncesi) ---\n");
        rez1.ozetYazdir();
        System.out.println("\n");
        rez2.ozetYazdir();
        System.out.println("\n");
        rez3.ozetYazdir();
        System.out.println("\n");
        rez4.ozetYazdir();
        System.out.println("\n");


        System.out.println("\n--- Aynı Odayı Kullanan İki Rezervasyon ücretleri (Güncelleme Öncesi) ---");
        System.out.println("1.rezervasyon: " + rez1.toplamUcret());
        System.out.println("2.rezervasyon: " + rez2.toplamUcret());

        oda204.fiyatGuncelle(20.0);

        System.out.println("\n--- Aynı Odayı Kullanan İki Rezervasyon (%20 Fiyat Artışı Sonrası) ---");
        System.out.println("1.rezervasyon: " + rez1.toplamUcret());
        System.out.println("2.rezervasyon: " + rez2.toplamUcret());


        //Misafir hataliTelefon = new Misafir("Ali", "Veli", "055512345678");
        // Rezervasyon kapasiteAsimi = new Rezervasyon(misafir1, oda101, 2, 2);
        // Oda gecersizFiyat = new Oda(102, "Tek", 1, -500.0);
        // Oda gecersizOdaTipi = new Oda (102, "Tekistan", 1, 500.0);


        }
    }

