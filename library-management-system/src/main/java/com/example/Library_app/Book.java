package com.example.Library_app;

public class Book {

private final int bookId;
private final String title;
private final String author;
private final int quantity;
private final int originalQuantity;

public Book(int bookId,String title, String author,int quantity,int originalQuantity){
    this.bookId=bookId;
    this.title=title;
    this.author=author;
    this.quantity=quantity;
    this.originalQuantity=originalQuantity;
}


public int getBookId(){
    return bookId;
}
public String getTitle(){
    return title;
}
public String getAuthor(){
    return author;
}
public int getQuantity(){
    return quantity;
}
public int getOriginalQuantity(){ return originalQuantity; }
}
