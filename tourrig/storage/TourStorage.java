package tourrig.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import tourrig.rig.*;

public class TourStorage
{
    public Guitarist createGuitaristFromKeyboard(Scanner sc)
    {
        System.out.print("Gitáros neve: ");
        String name = sc.nextLine();

        System.out.print("Band neve: ");
        String bandName = sc.nextLine();

        Guitarist guitarist = new Guitarist(name, bandName);

        System.out.print("Turnéállomások száma: ");
        int stopCount = Integer.parseInt(sc.nextLine().strip());
        for (int i = 0; i < stopCount; i++)
        {
            System.out.print((i + 1) + ". állomás: ");
            guitarist.addTourStop(sc.nextLine());
        }

        System.out.print("Felszerelések száma: ");
        int gearCount = Integer.parseInt(sc.nextLine().strip());
        for (int i = 0; i < gearCount; i++)
        {
            System.out.print("Felszerelés típusa (GUITAR, AMP, PEDAL): ");
            GearType type = GearType.valueOf(sc.nextLine().strip().toUpperCase());

            System.out.print("Felszerelés leírása/megjegyzése: ");
            String note = sc.nextLine();

            guitarist.addGear(type, note);
        }

        return guitarist;
    }

    public PedalBoard createPedalBoardFromKeyboard(Scanner sc)
    {
        System.out.print("Pedálok száma a boardon: ");
        int count = Integer.parseInt(sc.nextLine().strip());

        PedalBoard board = new PedalBoard();
        for (int i = 0; i < count; i++)
        {
            System.out.print((i + 1) + ". pedál neve: ");
            String name = sc.nextLine();

            System.out.print("Bekapcsolva legyen? (true/false): ");
            boolean active = Boolean.parseBoolean(sc.nextLine().strip());

            board.addPedal(name, active);
        }

        return board;
    }

    public Setlist createSetlistFromKeyboard(Scanner sc)
    {
        System.out.print("Koncert neve: ");
        String gigName = sc.nextLine();

        Setlist setlist = new Setlist(gigName);

        System.out.print("Dalok száma: ");
        int count = Integer.parseInt(sc.nextLine().strip());
        for (int i = 0; i < count; i++)
        {
            System.out.print((i + 1) + ". dal címe: ");
            String title = sc.nextLine();

            System.out.print("Dal hossza (másodperc): ");
            int seconds = Integer.parseInt(sc.nextLine().strip());

            System.out.print("Hangolás (üresen hagyva Standard): ");
            String tuning = sc.nextLine();

            setlist.addSong(title, seconds, tuning);
        }

        return setlist;
    }

    public Setlist loadSetlistFromFile(Path file) throws IOException
    {
        Path target = resolvePath(file);
        List<String> lines = Files.readAllLines(target, StandardCharsets.UTF_8);
        Setlist setlist = new Setlist(lines.get(0));
        int count = Integer.parseInt(lines.get(1).strip());

        for (int i = 0; i < count; i++)
        {
            String[] parts = lines.get(2 + i).split("\\|", -1);
            int seconds = Integer.parseInt(parts[1].strip());
            String tuning;
            if (parts.length > 2)
            {
                tuning = parts[2];
            }
            else
            {
                tuning = "Standard";
            }
            setlist.addSong(parts[0], seconds, tuning);
        }

        return setlist;
    }

    private Path resolvePath(Path file)
    {
        if (Files.exists(file))
        {
            return file;
        }
        Path inData = Path.of("data").resolve(file.getFileName());
        if (Files.exists(inData))
        {
            return inData;
        }
        Path inTourrigData = Path.of("tourrig", "data").resolve(file.getFileName());
        if (Files.exists(inTourrigData))
        {
            return inTourrigData;
        }
        return file;
    }
}