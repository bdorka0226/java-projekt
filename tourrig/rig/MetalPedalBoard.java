package tourrig.rig;

import java.util.*;

public class MetalPedalBoard extends PedalBoard
{
    private final List<String> highGainPedals = new ArrayList<>();

    public MetalPedalBoard(String... initialPedals)
    {
        super(initialPedals);
    }

    public void addHighGainPedal(String name, boolean activeByDefault)
    {
        addPedal(name, activeByDefault);
        String clean = name.strip();
        if (!highGainPedals.contains(clean))
        {
            highGainPedals.add(clean);
        }
    }

    public void engageHighGain()
    {
        for (String pedal : highGainPedals)
        {
            addPedal(pedal, true);
        }
    }

    public List<String> getHighGainPedals()
    {
        return new ArrayList<>(highGainPedals);
    }
}