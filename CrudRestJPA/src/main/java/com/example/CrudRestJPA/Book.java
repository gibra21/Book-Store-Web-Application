package com.example.CrudRestJPA;

// Jakarta allows you to create java bean, means when we run it, make sure book is in our database
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// turns this java class into a mysql table, without entity, java would think it is a normal java class which is not the case
@Entity
public class Book {

    @Id
    // tells the mysql, automatically create the id numbers
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // fields

    private String title;
    private String author;
    private double price;
    private String imageURL;

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    // Turns an object into readable text
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", imageURL='" + imageURL + '\'' +
                '}';
    }

    public Book() {

    }

    public Book(int id) {
        this.id = id;
    }
}
