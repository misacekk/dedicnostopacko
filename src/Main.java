import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vozidlo> seznam = new ArrayList<>();
        seznam.add(new Auto("SPZ0", "ELEKTROFEDÁK", "3.L", 2022, 8));
        seznam.add(new Auto("SPZ1", "GASOS", "3.I", 2025, 4));
        seznam.add(new Auto("SPZ2", "ALZA", "4.I", 2023, 2));

        seznam.add(new Motorka("SPZ3", "DAVID", "2.I", 2024, "rychlý"));
        seznam.add(new Motorka("SPZ4", "KUBA", "1.I", 2021, "rychlejší"));

        for (Vozidlo voz : seznam) {
            System.out.println(voz);
        }
        Vozidlo nejstarsi = seznam.get(0);
        for (Vozidlo n : seznam) {
            if (n.getRokVyroby() < nejstarsi.getRokVyroby()) {
                nejstarsi = n;
            }
        }
        int celkemDveri = 0;
        for (Vozidlo d : seznam) {
            if (d instanceof Auto)
                celkemDveri += ((Auto) d).getPocetDveri();
        }

        int celkoveAut = 0;
        for (Vozidlo a : seznam) {
            if (a instanceof Auto)
                celkoveAut++;

        }
        int celkoveMotorek = 0;
        for (Vozidlo m : seznam) {
            if (m instanceof Motorka)
                celkoveMotorek++;

        }
        int celkoveVozidel = seznam.size();

        int prumerneStari = 0;
        for (Vozidlo s : seznam) {
            if (s instanceof Motorka)
                prumerneStari += (((Motorka) s).getRokVyroby())/celkoveMotorek;
        }
        Vozidlo nejnovejsi = seznam.get(0);
        for (Vozidlo e : seznam) {
            if (e.getRokVyroby() > nejstarsi.getRokVyroby()) {
                nejnovejsi = e;
            }
        }

        System.out.println("...............................................");
        System.out.println("Nejstarší SPZ: "+nejstarsi);
        System.out.println("Celkový počet aut: "+celkoveAut);
        System.out.println("Celkový počet motorek: "+celkoveMotorek);
        System.out.println("Celkový počet vozidel: "+celkoveVozidel);
        System.out.println("Celkový počet dveří: "+celkemDveri);
        System.out.println("Průměrné stáří: "+prumerneStari);
        System.out.println("Nejnovější motorka: "+nejnovejsi);
System.out.println();
        System.out.println("Napiš SPZ");

        String spzet = sc.nextLine();
        for (int i = 0; i < seznam.size(); i++) {
            if(seznam.get(i).getSpz().equals(spzet)) {
                seznam.get(i).toString();
            }
        }
        if (spzet.equals("SPZ0")) {
        System.out.println("Existuje");}
        if (spzet.equals("SPZ1")) {
            System.out.println("Existuje");}
        if (spzet.equals("SPZ2")) {
            System.out.println("Existuje");}
        if (spzet.equals("SPZ3")) {
            System.out.println("Existuje");}
        if (spzet.equals("SPZ4")) {
            System.out.println("Existuje");}
        else {
            System.out.println("Neexistuje");
        }
    }
}