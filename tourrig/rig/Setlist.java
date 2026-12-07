package tourrig.rig;

import java.util.*;

public class Setlist implements Iterable<String>
{
    private final String gigName;
    private final List<String> titles = new ArrayList<>();
    private final List<Integer> durations = new ArrayList<>();
    private final List<String> tunings = new ArrayList<>();
    private int cursor = 0;

    public Setlist(String gigName)
    {
        if (gigName == null || gigName.isBlank())
        {
            throw new IllegalArgumentException("A koncert neve nem lehet üres.");
        }
        this.gigName = gigName.strip();
    }

    public void addSong(String title, int durationSeconds, String tuning)
    {
        if (title == null || title.isBlank())
        {
            throw new IllegalArgumentException("A dal címe nem lehet üres.");
        }
        if (durationSeconds <= 0)
        {
            throw new IllegalArgumentException("A dal hossza pozitív kell legyen.");
        }
        String cleanTuning;
        if (tuning == null || tuning.isBlank())
        {
            cleanTuning = "Standard";
        }
        else
        {
            cleanTuning = tuning.strip();
        }
        titles.add(title.strip());
        durations.add(durationSeconds);
        tunings.add(cleanTuning);
    }

    public void swapSongs(int idxA, int idxB)
    {
        checkIndex(idxA);
        checkIndex(idxB);
        if (idxA == idxB)
        {
            return;
        }
        String tempTitle = titles.get(idxA);
        titles.set(idxA, titles.get(idxB));
        titles.set(idxB, tempTitle);

        int tempDuration = durations.get(idxA);
        durations.set(idxA, durations.get(idxB));
        durations.set(idxB, tempDuration);

        String tempTuning = tunings.get(idxA);
        tunings.set(idxA, tunings.get(idxB));
        tunings.set(idxB, tempTuning);
    }

    public boolean songTitleContains(int index, String fragment)
    {
        checkIndex(index);
        if (fragment == null)
        {
            return false;
        }
        return titles.get(index).toLowerCase().contains(fragment.toLowerCase());
    }

    public int getTotalDurationSeconds()
    {
        int sum = 0;
        for (int i = 0; i < durations.size(); i++)
        {
            sum = sum + durations.get(i);
        }
        return sum;
    }

    public String getFormattedTotalDuration()
    {
        int total = getTotalDurationSeconds();
        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int seconds = total % 60;
        if (hours > 0)
        {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%02d:%02d", minutes, seconds);
    }

    public boolean hasNextSong()
    {
        return cursor < titles.size();
    }

    public String nextSong()
    {
        if (!hasNextSong())
        {
            return null;
        }
        String title = titles.get(cursor);
        int sec = durations.get(cursor);
        String tuning = tunings.get(cursor);
        cursor = cursor + 1;
        return title + " (" + formatDuration(sec) + ", " + tuning + ")";
    }

    public void fromTheBeginning()
    {
        cursor = 0;
    }

    public <T> List<T> copyReverse(List<T> source)
    {
        List<T> reversed = new ArrayList<>();
        if (source == null)
        {
            return reversed;
        }
        for (int i = source.size() - 1; i >= 0; i--)
        {
            reversed.add(source.get(i));
        }
        return reversed;
    }

    public List<String> getTitles()
    {
        return new ArrayList<>(titles);
    }

    public List<Integer> getDurations()
    {
        return new ArrayList<>(durations);
    }

    public List<String> getTunings()
    {
        return new ArrayList<>(tunings);
    }

    public int getSongCount()
    {
        return titles.size();
    }

    public String getGigName()
    {
        return gigName;
    }

    public Iterator<String> repeatIterator(int rounds)
    {
        return new Iterator<String>()
        {
            private int currentRound = 0;
            private int index = 0;

            @Override
            public boolean hasNext()
            {
                return !titles.isEmpty() && currentRound < rounds;
            }

            @Override
            public String next()
            {
                if (!hasNext())
                {
                    throw new NoSuchElementException();
                }
                String title = titles.get(index);
                index = index + 1;
                if (index >= titles.size())
                {
                    index = 0;
                    currentRound = currentRound + 1;
                }
                return title;
            }
        };
    }

    @Override
    public Iterator<String> iterator()
    {
        return repeatIterator(1);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (!(obj instanceof Setlist))
        {
            return false;
        }
        Setlist other = (Setlist) obj;
        return Objects.equals(this.gigName, other.gigName)
            && Objects.equals(this.titles, other.titles)
            && Objects.equals(this.durations, other.durations)
            && Objects.equals(this.tunings, other.tunings);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(gigName, titles, durations, tunings);
    }

    private String formatDuration(int seconds)
    {
        int mins = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", mins, secs);
    }

    private void checkIndex(int index)
    {
        if (index < 0 || index >= titles.size())
        {
            throw new IndexOutOfBoundsException("Érvénytelen dalindex: " + index);
        }
    }

    @Override
    public String toString()
    {
        return "Setlist [" + gigName + "] - " + titles.size() + " dal, összidő: " + getFormattedTotalDuration();
    }
}