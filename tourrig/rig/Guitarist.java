package tourrig.rig;

import java.util.*;

public class Guitarist
{
    private final String name;
    private final String bandName;
    private final List<String> tourStops = new ArrayList<>();
    private final Map<GearType, List<String>> gear = new HashMap<>();
    private int stopCounter = 0;

    public Guitarist(String name, String bandName)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("A gitáros neve nem lehet üres.");
        }
        if (bandName == null || bandName.isBlank())
        {
            throw new IllegalArgumentException("A banda neve nem lehet üres.");
        }
        this.name = name.strip();
        this.bandName = bandName.strip();
    }

    public String getName()
    {
        return name;
    }

    public String getBandName()
    {
        return bandName;
    }

    public void addGear(GearType type, String note)
    {
        if (type == null)
        {
            throw new IllegalArgumentException("A felszerelés típusa nem lehet null.");
        }
        List<String> notes;
        if (!hasGear(type))
        {
            notes = new ArrayList<>();
            gear.put(type, notes);
        }
        else
        {
            notes = gear.get(type);
        }
        if (note != null && !note.isBlank())
        {
            notes.add(note.strip());
        }
    }

    public boolean hasGear(GearType type)
    {
        return gear.containsKey(type);
    }

    public List<GearType> getGear()
    {
        List<GearType> copy = new ArrayList<>();
        for (GearType type : gear.keySet())
        {
            copy.add(type);
        }
        return copy;
    }

    public List<String> getGearNotes(GearType type)
    {
        List<String> notes = gear.get(type);
        if (notes == null)
        {
            return new ArrayList<>();
        }
        List<String> copy = new ArrayList<>();
        for (String item : notes)
        {
            copy.add(item);
        }
        return copy;
    }

    public void addTourStop(String stop)
    {
        if (stop == null || stop.isBlank())
        {
            throw new IllegalArgumentException("A turnéállomás nem lehet üres.");
        }
        tourStops.add(stop.strip());
    }

    public String nextStop()
    {
        if (stopCounter >= tourStops.size())
        {
            return null;
        }
        String stop = tourStops.get(stopCounter);
        stopCounter = stopCounter + 1;
        return stop;
    }

    public void resetStops()
    {
        stopCounter = 0;
    }

    public List<String> getTourStops()
    {
        List<String> copy = new ArrayList<>();
        for (String stop : tourStops)
        {
            copy.add(stop);
        }
        return copy;
    }

    public int getTourStopCount()
    {
        return tourStops.size();
    }

    @Override
    public String toString()
    {
        return name + " (" + bandName + ") - állomások: " + tourStops.size() + ", felszerelés: " + gear.keySet();
    }
}