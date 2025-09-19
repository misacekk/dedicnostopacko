public class Motorka extends Vozidlo {
    private String typMotoru;


    public Motorka(String spz, String vyrobce, String model, int rokVyroby, String typMotoru) {
        super(spz, vyrobce, model, rokVyroby);
        this.typMotoru = typMotoru;

    }

    public void setTypMotoru(String typMotoru) {
        this.typMotoru = typMotoru;
    }

    public String getTypMotoru() {
        return typMotoru;
    }

    @Override
    public String toString() {
        return "SPZ: [" + spz + "], Výrobce: [" + vyrobce + "], Model: [" + model + "], Rok výroby: [" + rokVyroby + "], Typ Motoru: [" + typMotoru + "]";
    }
}
