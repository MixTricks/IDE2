public class Song extends MediaItem {
    private String artist;
    private double length; //minutes
    private String album;


    public Song(String title, String genre, int year, String artist, double length, String album) {
        super(title, genre, year);
        this.artist = artist;
        this.length = length;
        this.album = album;
    }
}