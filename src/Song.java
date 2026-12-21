public class Song{
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays = 0;
    private int likes = 0;

    public Song(String title, Artist artist, int seconds){
        if(title == null || title.isBlank()){
            this.title = "Untitled";
        }
        else{
            this.title = title.trim();
        }
        if(artist == null){
            this.artist = new Artist(null, null, 0);
        }
        else{
            this.artist = artist;
        }
        if( 1 <= seconds && seconds <= 3600){
            this.seconds = seconds;
        }
        else{
            this.seconds = 0;
        }
    }

    public String getTitle(){ return title; }
    public Artist getArtist(){ return artist; }
    public int getSeconds(){ return seconds; }
    public int getPlays(){ return plays; }
    public int getLikes(){ return likes; }

    public void play(){
        if(plays < Integer.MAX_VALUE)plays++;
    }

    public boolean like(){
        if(likes >= plays)return false;
        likes++;
        return true;
    }

    public double likeRate(){
        if(plays == 0){
            return 0.0;
        }
        return (double) likes / plays;
    }

    public String duration(){
        if(seconds == 0){
            return "-:--";
        }
        int minut = seconds / 60;
        int sec = seconds % 60;
        return String.format("%d:%02d", minut, sec);
    }

    @Override
    public String toString(){
        return title + " — " + artist.getName() + " [" + duration() + ", plays: " + plays + ", likes: " + likes + "]";
    }
}
