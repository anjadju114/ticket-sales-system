package obracun;

public class ObracunRacuna {

    public static double izracunajPopust(int kolicina) {
        return kolicina > 10 ? 0.2 : 0.0;
    }

    public static double izracunajIznos(int kolicina, double cena) {
        return kolicina * cena * (1 - izracunajPopust(kolicina));
    }
}
