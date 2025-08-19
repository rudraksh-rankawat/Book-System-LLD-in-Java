public class Book {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private double price;
    private int year;
    private String genre;

    public Book(String title, String author, double userRating, int reviews, double price, int year, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }

    //getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getUserRating() { return userRating; }
    public int getReviews() {return reviews; }
    public double getPrice() { return price; }
    public int getYear() { return year; }
    public String getGenre() {return genre;}

    //setters
    public void setTitle(String title) {this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setUserRating(double userRating) { this.userRating = userRating;}
    public void setReviews(int reviews) { this.reviews = reviews; }
    public void setPrice(double price) { this.price = price; }
    public void setYear(int year) { this.year = year; }
    public void setGenre(String genre) { this.genre = genre; }

    public void printDetails() {
        
        System.out.println(this.title + " by " + this.author);
        System.out.println("  Rating: " + this.userRating); 
        System.out.println("  Reviews: " + this.reviews); 
        System.out.println("  Price: " + this.price); 
        System.out.println("  Genre: " + this.genre); 
        
    }
}