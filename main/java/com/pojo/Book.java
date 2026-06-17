package com.pojo;

// 1. Imports
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

// 2. Class-level annotations
@Entity
@Table

// 3. Class declaration
public class Book {

    // 4. Fields (Variables)

    @Id
    @Column(name = "book_id")
    private int bookid;

    @Column(name = "book_name")
    private String bookname;

    @Column(name = "author")
    private String author;

    @Column(name = "price")
    private double price;

    // 5. Constructors

    // Default Constructor (Mandatory)
    public Book() {
        super();
    }

    // Parameterized Constructor
    public Book(int bookid, String bookname, String author, double price) {
        super();
        this.bookid = bookid;
        this.bookname = bookname;
        this.author = author;
        this.price = price;
    }

    // 6. Getters and Setters

    public int getBookid() {
        return bookid;
    }

    public void setBookid(int bookid) {
        this.bookid = bookid;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // 7. toString() method

    @Override
    public String toString() {
        return "Book [bookid=" + bookid +
               ", bookname=" + bookname +
               ", author=" + author +
               ", price=" + price + "]";
    }
}