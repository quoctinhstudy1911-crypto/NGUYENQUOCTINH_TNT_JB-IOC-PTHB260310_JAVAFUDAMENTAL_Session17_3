package com.stu.library.entity;

import java.math.BigDecimal;

public class Book {

    private Long id;

    private String title;

    private String author;

    private int publishedYear;

    private BigDecimal price;

    public Book() {
    }

    public Book(Long id,
                String title,
                String author,
                int publishedYear,
                BigDecimal price) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {

        return String.format(
                "%-5d %-30s %-25s %-10d %-10.2f",
                id,
                title,
                author,
                publishedYear,
                price
        );
    }
}