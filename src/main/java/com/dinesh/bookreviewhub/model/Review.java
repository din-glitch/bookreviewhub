package com.dinesh.bookreviewhub.model;

public class Review {

    private int id;
    private String bookName;
    private String reviewer;
    private String comments;

    public Review() {}

    public Review(int id, String bookName, String reviewer, String comments) {
        this.id = id;
        this.bookName = bookName;
        this.reviewer = reviewer;
        this.comments = comments;
    }

    // Getters & Setters

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getReviewer() {
        return reviewer;
    }
    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }
}
