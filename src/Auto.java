public class Auto extends Vozidlo {
    private int pocetDveri;

    public Auto(String spz, String vyrobce, String model, int rokVyroby, int pocetDveri) {
        super(spz, vyrobce, model, rokVyroby);
        this.pocetDveri = pocetDveri;
    }

    public void setPocetDveri(int pocetDveri) {
        this.pocetDveri = pocetDveri;
    }

    public int getPocetDveri() {
        return pocetDveri;
    }

    @Override
    public String toString() {
        return "SPZ: [" + spz + "], Výrobce: [" + vyrobce + "], Model: [" + model + "], Rok výroby: [" + rokVyroby + "], Počet dveří: [" + pocetDveri + "]";
    }
}
