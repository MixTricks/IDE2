public class MediaItem {
    //instance vars
    String title;
    String genre;
    int year;
    double rating;
    boolean favorite;

    //constructor(s)
    public MediaItem (String title, String genre, int year) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = 0.0;
        this.favorite = false;
    }

    //toggles the boolean to favorite or not
    public void toggleFavorite() {
        if (favorite == false) {
            favorite = true;
            return;
        } else {
            favorite = false;
            return;
        }

    }//ends the toggleFavorite

    //rating method
    public double rateItem(double r){
        if (r < 0) r = 0;
        if (r > 5) r =5;
        rating = r;
        return rating;
    }//got it from your email

    //takes the current year minus the media item's
    public int yearsOld() {
        int yearsOld;

        yearsOld = 2025 - year;
        return yearsOld;
    }//ends the yearsOld

    //all the setters and getters lie here.
    public String getTitle() {
        return title;
    }//ends the getTitle

    public String getGenre() {
        return genre;
    }//ends the getGenre

    public int getYear() {
        return year;
    }//ends getYear

    public double getRating() {
        return rating;
    }//ends getRating

    public boolean isFavorite() {
        return favorite;
    }//ends isFavorite

    private void setTitle(String title) {
        this.title = title;
    }//ends setTitle

    private void setGenre(String genre) {
        this.genre = genre;
    }//ends setGenre

    private void setYear(int year) {
        this.year = year;
    }//ends setYear

    private void setRating(double rating) {
        this.rating = rating;
    }//ends setRating

    private void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }//ends setFavorite

    //display method
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating);
        System.out.println("Favorite: " + favorite);
    }
}
