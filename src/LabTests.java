public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // normal cases
        check("artist toString", artist.toString().equals("Aru Nova (pop, since 2018)"));
        Song song = new Song("A", artist, 185);
        check("duration 3:05", song.duration().equals("3:05"));
        song.play();
        check("like after play", song.like() && song.getLikes() == 1);
        Playlist list = new Playlist("Mix", 3);
        Song second = new Song("B", artist, 100);
        check("add songs", list.add(song) && list.add(second) && list.getCount() == 2);
        check("total seconds", list.totalSeconds() == 285);
        check("moveUp swaps", list.moveUp(1) && list.get(0) == second && list.get(1) == song);

        // boundary cases
        check("debut year 1900 kept", new Artist("x", "y", 1900).getDebutYear() == 1900);
        check("debut year 2027 unknown", new Artist("x", "y", 2027).getDebutYear() == 0);
        check("3600 seconds kept", new Song("x", artist, 3600).getSeconds() == 3600);
        check("3601 seconds unknown", new Song("x", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("x", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("x", 101).getCapacity() == 100);

        // invalid cases
        check("null artist name", new Artist(null, "pop", 2000).getName().equals("Unknown artist"));
        check("blank title", new Song("  ", artist, 10).getTitle().equals("Untitled"));
        check("like without play", !new Song("x", artist, 10).like());
        check("add null", !list.add(null));
        check("add same object twice", !list.add(song));
        check("bad index", list.get(-1) == null && list.remove(2) == null);
        check("moveUp(0)", !list.moveUp(0));

        // copy
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", list.get(0) == second);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
