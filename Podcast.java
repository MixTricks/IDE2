public class Podcast extends MediaItem {
    private String host;
    private int episodes;
    private double avgLength; //minutes/episodes


    public Podcast(String title, String genre, int year, String host, int episodes, double avgLength) {
        super(title, genre, year);
        this.host = host;
        this.episodes = episodes;
        this.avgLength = avgLength;
    }
}