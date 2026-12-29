package obracun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ObracunRacunaTest {

    @Test
    public void desetKarataNemaPopust() {
        double iznos = ObracunRacuna.izracunajIznos(10, 1000);
        assertEquals(10000, iznos, 0.001);
    }

    @Test
    public void jedanaestKarataImaPopust() {
        // 11 * 1000 = 11000, minus 20% (2200) = 8800
        double iznos = ObracunRacuna.izracunajIznos(11, 1000);
        assertEquals(8800, iznos, 0.001);
    }

    @Test
    public void stoKarataImaPopust() {
        // 100 * 1000 = 100000, minus 20% (20000) = 80000
        double iznos = ObracunRacuna.izracunajIznos(100, 1000);
        assertEquals(80000, iznos, 0.001);
    }

    @Test
    public void nulaKarataKostaNula() {
        double iznos = ObracunRacuna.izracunajIznos(0, 1000);
        assertEquals(0, iznos, 0.001);
    }
}
