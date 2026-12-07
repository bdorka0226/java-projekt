package tourrig.rig;

import java.util.*;

public class PedalBoard
{
    private final List<String> chain = new ArrayList<>();
    private final Map<String, Boolean> engaged = new LinkedHashMap<>();

    public PedalBoard(String... initialPedals)
    {
        if (initialPedals != null)
        {
            for (String pedal : initialPedals)
            {
                addPedal(pedal, false);
            }
        }
    }

    public void addPedal(String name, boolean activeByDefault)
    {
        String clean = validateName(name);
        if (!chain.contains(clean))
        {
            chain.add(clean);
        }
        engaged.put(clean, activeByDefault);
    }

    public void togglePedal(String name)
    {
        String clean = validateName(name);
        if (!engaged.containsKey(clean))
        {
            throw new IllegalArgumentException("Nincs ilyen pedál a boardon: " + clean);
        }
        boolean current = engaged.get(clean);
        engaged.put(clean, !current);
    }

    public void swapPedals(int idxA, int idxB)
    {
        checkIndex(idxA);
        checkIndex(idxB);
        if (idxA == idxB)
        {
            return;
        }
        String temp = chain.get(idxA);
        chain.set(idxA, chain.get(idxB));
        chain.set(idxB, temp);
    }

    public List<String> getChain()
    {
        return new ArrayList<>(chain);
    }

    public Map<String, Boolean> getPedalStates()
    {
        return new LinkedHashMap<>(engaged);
    }

    public int getActivePedalCount()
    {
        int count = 0;
        for (Boolean isActive : engaged.values())
        {
            if (isActive)
            {
                count++;
            }
        }
        return count;
    }

    private String validateName(String name)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("A pedál neve nem lehet üres.");
        }
        return name.strip();
    }

    private void checkIndex(int index)
    {
        if (index < 0 || index >= chain.size())
        {
            throw new IndexOutOfBoundsException("Érvénytelen pozíció a láncban: " + index);
        }
    }

    @Override
    public String toString()
    {
        String result = "PedalBoard -> ";
        for (int i = 0; i < chain.size(); i++)
        {
            String pedal = chain.get(i);
            Boolean isActive = engaged.get(pedal);
            String status;
            if (isActive != null && isActive == true)
            {
                status = "ON";
            }
            else
            {
                status = "OFF";
            }
            result = result + pedal + "[" + status + "]";
            if (i < chain.size() - 1)
            {
                result = result + " -> ";
            }
        }
        return result;
    }
}