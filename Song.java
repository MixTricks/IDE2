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

    //play a "sample" of the song.

    public void playSample() {
        System.out.println("Playing sample of \"" + title + "\" by " + artist + "...");
    }

    //displays if it is from an album or not.
    public boolean isFromAlbum (String albumName) {
        boolean FromAlbum;
        FromAlbum = false;

        if (Boolean.parseBoolean(albumName = album)) {
            FromAlbum = true;
            System.out.println("From album '" + album + "'? " + FromAlbum);
        } else {
            System.out.println("From album '" + album + "'? " + FromAlbum);
        }
        return FromAlbum;
    }//ends isFromAlbum

    //getters and setters
    public String getArtist () {
        return artist;
    }//ends getArtist

    public double getLength() {
        return length;
    }//ends getLength

    public String getAlbum() {
        return album;
    }//ends getAlbum

    private void setArtist (String artist){
        this.artist = artist;
    }//ends setArtist

    private void setLength(double length){
        this.length = length;
    }//ends setLength

    private void setAlbum(String album) {
        this.album = album;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Artist: " + artist);
        System.out.println("Length (min): " + length);
        System.out.println("Album: " + album);
        System.out.println("-----------------------\n");
    }
}