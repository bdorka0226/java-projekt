package tourrig;

import java.io.IOException;
import java.nio.file.Path;
import tourrig.rig.*;
import tourrig.storage.TourStorage;

public class TourApp
{
    public static void main(String[] args)
    {
        Guitarist guitarist = new Guitarist("Eddie Van Halen", "Van Halen");
        guitarist.addGear(GearType.GUITAR, "Frankenstrat");
        guitarist.addGear(GearType.AMP, "EVH 5150");
        guitarist.addGear(GearType.PEDAL, "Phaser");
        guitarist.addGear(GearType.PEDAL, "Flanger");
        guitarist.addTourStop("2026-11-02 - Los Angeles, Forum");
        guitarist.addTourStop("2026-12-12 - Budapest, Puskas Arena");

        PedalBoard board = new PedalBoard("Phaser", "Flanger");
        board.togglePedal("Flanger");
        board.swapPedals(0, 1);

        TourStorage storage = new TourStorage();
        Setlist setlist;

        try
        {
            setlist = storage.loadSetlistFromFile(Path.of("setlist.txt"));
        }
        catch (IOException e)
        {
            setlist = new Setlist("2026-12-12 - Budapest, Puskas Arena");
            setlist.addSong("Aftershock", 250, "Drop D");
            setlist.addSong("Mean street", 340, "");
            setlist.addSong("Ain't talkin 'bout love", 270, "Drop C#");
        }

        System.out.println(guitarist);
        System.out.println(board);
        System.out.println(setlist);

        while (setlist.hasNextSong())
        {
            System.out.println(" - " + setlist.nextSong());
        }
    }
}