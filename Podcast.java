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

    //calculate the total minutes rounded.
    public double totalContentMinutes() {
        double time;

        time = avgLength * episodes;
        return time;
    }//ends the calculations

    //promotion!
    public void promote() {
        System.out.println("Check out " + host + "'s latest episode of \"" + title + "\"!");
    }//ends the promotion.

    //getters and setters

    public String getHost() {
        return host;
    }//ends getHost

    public int getEpisodes() {
        return episodes;
    }//ends getEpisodes

    public double getAvgLength() {
        return avgLength;
    }//ends getAvgLength

    private void setHost(String host) {
        this.host = host;
    }//ends setHost

    private void setEpisodes(int episodes) {
        this.episodes = episodes;
    }//ends setEpisodes

    private void setAvgLength(double avgLength) {
        this.avgLength = avgLength;
    }//ends setAvgLength

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Host: " + host);
        System.out.println("Episodes: " + episodes);
        System.out.println("Average Length: "+ avgLength);
        System.out.println("-----------------------\n");
    }
}