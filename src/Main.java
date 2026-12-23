public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);

        Song leon = new Song("Leon", aru, 185);
        Song sky = new Song("Night Sky", aru, 210);
        Song road = new Song("Long Road", steppe, 242);
        Song river = new Song("River", steppe, 198);

        System.out.println("--- Invalid input ---");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song("", null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist morning = new Playlist("Morning", 10);
        Playlist gym = new Playlist("Gym", 5);
        morning.add(leon);
        morning.add(sky);
        morning.add(road);
        gym.add(river);
        gym.add(leon);

        morning.playAll();
        morning.playAll();
        morning.playAll();
        gym.playAll();
        leon.like();
        leon.like();
        road.like();

        System.out.println("\n--- Reports ---");
        morning.printReport();
        gym.printReport();

        System.out.println("\n--- Shared song ---");
        System.out.println("Plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Plays in Gym: " + gym.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == gym.get(1)));

        System.out.println("\n--- moveUp, remove, mostPlayed ---");
        System.out.println("moveUp(2): " + morning.moveUp(2));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();
        System.out.println("Most played: " + morning.mostPlayed());

        System.out.println("\n--- getSongs returns a copy ---");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("morning.get(0): " + morning.get(0));
    }
}
