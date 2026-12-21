public class Main{
    public static void main(String[] args){
        Artist nova = new Artist("MOLDANAZAR", "synth-pop", 2011);
        Artist wave = new Artist("The Neighborhood", "rock", 2012);
        Song sayan = new Song("Sayan", nova, 185);
        Song akpenbirge = new Song("Akpen Birge", nova, 210);
        Song sweater = new Song("Sweater Weather", wave, 160);
        Song dissues = new Song("Daddy Issues", wave, 240);

        Artist invalidArtist = new Artist(" ", null, 1800);
        Song invalidSong = new Song(null, null, -5);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist favorites = new Playlist("Favorites", 5);
        Playlist commute = new Playlist("Commute", 4);
        favorites.add(sayan);
        favorites.add(akpenbirge);
        favorites.add(sweater);
        commute.add(dissues);
        commute.add(sayan);

        favorites.playAll();
        favorites.playAll();
        commute.playAll();
        sayan.like();
        sayan.like();
        akpenbirge.like();
        System.out.println("\nInitial playlists:");
        favorites.printReport();
        commute.printReport();
        System.out.println("sayan song plays in Favorites: " + favorites.get(0).getPlays());
        System.out.println("sayan song plays in Commute: " + commute.get(1).getPlays());

        System.out.println("\nMove sweater up: " + favorites.moveUp(2));
        System.out.println("Remove from Commute: " + commute.remove(0).getTitle());
        System.out.println("Most played in Favorites: " + favorites.mostPlayed().getTitle());
        Song[] copy = favorites.getSongs();
        copy[0] = null;
        System.out.println("After changing returned array, playlist first song: " + favorites.get(0).getTitle());
        favorites.printReport();
    }
}
