public class Movie extends MediaItem {
    private String director;
    private double duration;
    private String ratingCode; //example PG-13


    public Movie(String title, String genre, int year, String director, double duration, String ratingCode) {
        super(title, genre, year);
        this.director = director;
        this.duration = duration;
        this.ratingCode = ratingCode;
    }

    //checks to see if the movie is long or not
    public boolean isMovieLong() {
        boolean isLong;
        isLong = false;

        if (duration > 2.5) {
            isLong = true;
        }
        return isLong;
    }//ends the isMovieLong

    //getters and setters for movies
    public String getDirector() {
        return director;
    }//ends getDirector

    public double getDuration() {
        return duration;
    }//ends getDuration

    public String getRatingCode() {
        return ratingCode;
    }//ends getRatingCode

    private void setDirector(String director) {
        this.director = director;
    }//ends setDirector

    private void setDuration(double duration) {
        this.duration = duration;
    }//ends setDuration

    private void setRatingCode(String ratingCode) {
        this.ratingCode = ratingCode;
    }//ends setRatingCode

    //display the movie stuff
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Director: " + director);
        System.out.println("Duration: " + duration);
        System.out.println("Rating Code: " + ratingCode);
        System.out.println("-----------------------\n");
    }
}