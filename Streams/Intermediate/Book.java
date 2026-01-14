package Streams.Intermediate;

public class Book {
    String title;
    int publicationYear;
    String category;
    double price;


    public Book(String title,int publicationYear,double price,String category) {
        this.title = title;
        this.publicationYear=publicationYear;
        this.price=price;
        this.category=category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }
}
