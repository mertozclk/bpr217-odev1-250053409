public class Misafir {
    private String isim;
    private String soyisim;
    private String telefon;
    private String mesaj;

    public Misafir(String isim, String soyisim, String telefon) {
        if (isim == null || isim.isBlank()) {
            throw new IllegalArgumentException("isim null olamaz");
        }
        if (soyisim == null || soyisim.isBlank()) {
            throw new IllegalArgumentException("soyisim null olamaz");
        }
        if (!telefonGecerliMi(telefon)) {
            throw new IllegalArgumentException(mesaj);
        }

        this.isim = isim;
        this.soyisim = soyisim;
        this.telefon = telefon;
    }
    public String tamAd() {
        return isim + " " + soyisim;
    }

    private boolean telefonGecerliMi(String telefon) {
        mesaj = "";
        if (telefon == null || telefon.isBlank()) {
            mesaj = "Telefon numarası boş olamaz";
            return false;
        }
        if (telefon.length() != 11 && telefon.length() != 10) {
            mesaj = "Telefon numarası 11 veya 10 karakter olmalıdır";
            return false;
        }
        if (!telefon.matches("[0-9]+")) {
            mesaj = "Telefon numarası sadece rakamlardan oluşmalıdır";
            return false;
        }
        return true;
    }

    public String getIsim() {
        return isim;
    }

    public String getSoyisim() {
        return soyisim;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        if (!telefonGecerliMi(telefon)) {
            throw new IllegalArgumentException(mesaj);
        }
        this.telefon = telefon;

    }

}
