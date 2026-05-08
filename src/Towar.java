import java.util.HashMap;
import java.util.Locale;

/*
 * Klasa Towar opisuje pojedynczy towar.
 * Zawiera nazwę, kod VAT, ilość oraz rabat.
 */

public class Towar {
    private String nazwa;
    private String kodVat;
    private Double ilosc;
    private Double rabat;

    public static final double CENA_BAZOWA = 100.0;

    public Towar(String nazwa, String kodVat) {
        this.setNazwa(nazwa);
        this.setKodVat(kodVat);
        this.setIlosc(0.0);
        this.setRabat(0.0);
    }

    public Towar(String nazwa, String kodVat, Double ilosc, Double rabat) {
        this.setNazwa(nazwa);
        this.setKodVat(kodVat);
        this.setIlosc(ilosc);
        this.setRabat(rabat);
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        if (nazwa.length() > 30) {
            this.nazwa = nazwa.substring(0, 30);
        } else {
            this.nazwa = nazwa;
        }
    }

    public String getKodVat() {
        return kodVat;
    }

    public void setKodVat(String kodVat) {
        if (kodVat.equalsIgnoreCase("zw") || kodVat.equals("0") || kodVat.equals("8") || kodVat.equals("23")) {
            this.kodVat = kodVat.toLowerCase(Locale.ROOT);
        } else {
            this.kodVat = "23";
        }
    }

    public Double getIlosc() {
        return ilosc;
    }

    public void setIlosc(Double ilosc) {
        if (ilosc < 0.0) {
            this.ilosc = 0.0;
        } else if (ilosc > 200.0) {
            this.ilosc = 200.0;
        } else {
            this.ilosc = ilosc;
        }
    }

    public Double getRabat() {
        return rabat;
    }

    public void setRabat(Double rabat) {
        if (rabat < 0.0) {
            this.rabat = 0.0;
        } else if (rabat > 0.50) {
            this.rabat = 0.50;
        } else {
            this.rabat = rabat;
        }
    }

    public Double getStawkaVat(String kodVat) {
        HashMap<String, Double> stawkiVat = new HashMap<>();
        stawkiVat.put("zw", 0.0);
        stawkiVat.put("0", 0.0);
        stawkiVat.put("8", 0.08);
        stawkiVat.put("23", 0.23);
        return stawkiVat.getOrDefault(kodVat.toLowerCase(Locale.ROOT), 0.23);
    }

    public Double getCenaNettoSzt(String kodVat) {
        HashMap<String, Double> ceny = new HashMap<>();
        ceny.put("zw", 80.0);
        ceny.put("0", 90.0);
        ceny.put("8", 95.0);
        ceny.put("23", 100.0);
        return ceny.getOrDefault(kodVat.toLowerCase(Locale.ROOT), 100.0);
    }

    public Double obliczWartoscNetto() {
        return getCenaNettoSzt(this.kodVat) * this.ilosc;
    }

    public Double obliczKwoteVat() {
        return obliczWartoscNetto() * getStawkaVat(this.kodVat);
    }

    public Double obliczWartoscBrutto() {
        return obliczWartoscNetto() + obliczKwoteVat();
    }

    public Double obliczBruttoPoRabacie() {
        return obliczWartoscBrutto() * (1 - this.rabat);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "%s;%s;%.2f;%.2f;%.2f;%.2f;%.2f;%.2f",
                this.nazwa,
                this.kodVat,
                this.ilosc,
                this.rabat,
                obliczWartoscNetto(),
                obliczKwoteVat(),
                obliczWartoscBrutto(),
                obliczBruttoPoRabacie());
    }
}
