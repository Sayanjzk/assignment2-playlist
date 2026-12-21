public class LabTests{
    private static int passed;
    private static int failed;

    private static void check(String name, boolean condition){
        if(condition){
            passed++;
            System.out.println("PASS " + name);
        } else{
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args){
        Artist artist = new Artist("Aru", "pop", 2018);
        check("artist normal values", artist.getName().equals("Aru") && artist.getGenre().equals("pop") && artist.getDebutYear() == 2018);
        check("artist active from debut", artist.isActiveIn(2018) && !artist.isActiveIn(2017));
        check("artist invalid values", new Artist(null, " ", 1899).toString().equals("Unknown artist (other)"));
        check("artist last valid year", new Artist("A", "g", 2026).getDebutYear() == 2026);
        Song song = new Song("Track", artist, 185);
        check("song normal values", song.getArtist() == artist && song.duration().equals("3:05"));
        check("like before play rejected", !song.like() && song.getLikes() == 0);
        song.play();
        check("one like per play", song.like() && !song.like() && song.getLikes() == 1);
        check("rate is double", song.likeRate() == 1.0);
        check("zero play rate", new Song("X", artist, 1).likeRate() == 0.0);
        check("invalid song values", new Song(" ", null, 3601).getTitle().equals("Untitled") && new Song(null, null, 0).duration().equals("-:--"));
        check("last valid duration", new Song("X", artist, 3600).duration().equals("60:00"));
        Playlist list = new Playlist("List", 2);
        Song other = new Song("Other", artist, 30);
        check("playlist capacity boundaries", new Playlist(null, 0).getCapacity() == 1 && new Playlist("X", 101).getCapacity() == 100);
        check("add rejects null", !list.add(null));
        check("add songs", list.add(song) && list.add(other) && list.getCount() == 2);
        check("duplicate and full rejected", !list.add(song) && !list.add(new Song("Third", artist, 1)));
        check("bad indexes", list.get(-1) == null && list.remove(2) == null && !list.moveUp(0));
        check("move up", list.moveUp(1) && list.get(0) == other);
        check("remove shifts", list.remove(0) == other && list.get(0) == song && list.getCount() == 1);
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("getSongs returns array copy", list.get(0) == song && copy.length == 1);
        check("total seconds", list.totalSeconds() == 185);
        Playlist shared = new Playlist("Shared", 1);
        shared.add(song);
        shared.playAll();
        check("shared song object", shared.get(0) == list.get(0) && song.getPlays() == 2);
        check("most played empty", new Playlist("Empty", 1).mostPlayed() == null);
        Song tie = new Song("Tie", artist, 1);
        tie.play();
        tie.play();
        Playlist tied = new Playlist("Tied", 2);
        tied.add(song);
        tied.add(tie);
        check("most played first on tie", tied.mostPlayed() == song);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if(failed > 0) System.exit(1);
    }
}
