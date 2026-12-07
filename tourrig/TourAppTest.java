import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import tourrig.rig.GearType;
import tourrig.rig.Guitarist;
import tourrig.rig.PedalBoard;
import tourrig.rig.Setlist;
import tourrig.storage.TourStorage;

class TourAppTest
{
    @Test
    void testGuitarist()
    {
        Guitarist g = new Guitarist("Joe Perry", "Aerosmith");
        g.addGear(GearType.GUITAR, "Gibson Billie Lucille");
        g.addGear(GearType.GUITAR, "Gibson Les Paul");
        g.addGear(GearType.GUITAR, "BC Rich Perfect 10");
        g.addGear(GearType.AMP, "Marshall JCM800");
        g.addGear(GearType.PEDAL, "Tube Screamer");
        g.addGear(GearType.PEDAL, "Wah-Wah");
        g.addTourStop("2026-11-02 - Los Angeles, Hollywood Bowl");
        g.addTourStop("2026-12-12 - Budapest, Puskas Arena");

        assertEquals("Joe Perry", g.getName());
        assertEquals(2, g.getTourStopCount());
        assertTrue(g.hasGear(GearType.GUITAR));
        assertEquals(List.of("Tube Screamer", "Wah-Wah"), g.getGearNotes(GearType.PEDAL));
        assertEquals("2026-11-02 - Los Angeles, Hollywood Bowl", g.nextStop());
    }

    @Test
    void testPedalBoard()
    {
        PedalBoard board = new PedalBoard("Tube Screamer", "Wah-Wah");
        board.togglePedal("Wah-Wah");
        board.swapPedals(0, 1);

        assertEquals(List.of("Wah-Wah", "Tube Screamer"), board.getChain());
        assertEquals(1, board.getActivePedalCount());
        assertTrue(board.getPedalStates().get("Wah-Wah"));
        assertFalse(board.getPedalStates().get("Tube Screamer"));
    }

    @Test
    void testSetlistAndTxt() throws IOException
    {
        Setlist setlist = new Setlist("2026-12-12 - Budapest, Puskas Arena");
        setlist.addSong("Walk on down", 250, "Drop D");
        setlist.addSong("Train Kept A-Rollin'", 340, "");
        setlist.addSong("Back in the saddle", 270, "Drop C#");

        assertEquals(3, setlist.getSongCount());
        assertEquals(860, setlist.getTotalDurationSeconds());

        TourStorage storage = new TourStorage();
        Setlist fromFile = storage.loadSetlistFromFile(Path.of("setlist.txt"));
        assertEquals(5, fromFile.getSongCount());
    }

    @Test
    void testErrors()
    {
        assertThrows(IllegalArgumentException.class, () -> new Guitarist("", "Aerosmith"));

        PedalBoard board = new PedalBoard("Tube Screamer", "Wah-Wah");
        assertThrows(IllegalArgumentException.class, () -> board.togglePedal("Delay"));
        assertThrows(IndexOutOfBoundsException.class, () -> board.swapPedals(0, 5));

        Setlist setlist = new Setlist("2026-12-12 - Budapest, Puskas Arena");
        assertThrows(IllegalArgumentException.class, () -> setlist.addSong("", 250, "Drop D"));
        assertThrows(IllegalArgumentException.class, () -> setlist.addSong("Walk on down", 0, "Drop D"));
    }

    @ParameterizedTest
    @CsvSource({
        "250, 340, 270, 860, 14:20",
        "180, 240, 300, 720, 12:00",
        "1200, 1500, 1100, 3800, 1:03:20"
    })
    void testSetlistDurationsParameterized(int d1, int d2, int d3, int expectedTotal, String expectedFormatted)
    {
        Setlist setlist = new Setlist("2026-12-12 - Budapest, Puskas Arena");
        setlist.addSong("Song 1", d1, "Standard");
        setlist.addSong("Song 2", d2, "Drop D");
        setlist.addSong("Song 3", d3, "");

        assertEquals(expectedTotal, setlist.getTotalDurationSeconds());
        assertEquals(expectedFormatted, setlist.getFormattedTotalDuration());
    }

    @ParameterizedTest
    @CsvSource({
        "Phaser, true, 1",
        "Flanger, false, 0",
        "Delay, true, 1"
    })
    void testPedalBoardActiveCountParameterized(String pedalName, boolean activeByDefault, int expectedActive)
    {
        PedalBoard board = new PedalBoard("Tube Screamer", "Wah-Wah");
        board.addPedal(pedalName, activeByDefault);

        assertEquals(expectedActive, board.getActivePedalCount());
    }
}