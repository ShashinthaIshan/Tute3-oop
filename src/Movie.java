public class Movie {


    private String title;
    private String category;
    private Director director;
    private int numAward;


    public Movie(String title, String category, Director director) {
        this.title = title;
        this.category = category;
        this.director = director;

    }


    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public Director getDirector() {
        return director;
    }

    public int getNumAward() {
        return numAward;
    }


    public void setNumAward(int numAward) {
        this.numAward = numAward;
    }


    public String toString() {
        return "Movie Title: " + title + "\n"
                + "Category: " + category + "\n"
                + "Director: " + director.getName() + "\n"
                + "Number of Awards: " + numAward;
    }
}


