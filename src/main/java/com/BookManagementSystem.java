package com;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BookManagementSystem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Book_id;
	private String Book_Title;
	private String Book_Author;
	private double Book_price;
	public BookManagementSystem(int book_id, String book_Title, String book_Author, double book_price) {
		Book_id = book_id;
		Book_Title = book_Title;
		Book_Author = book_Author;
		Book_price = book_price;
	}
	public BookManagementSystem() {
	}
	public int getBook_id() {
		return Book_id;
	}
	public void setBook_id(int book_id) {
		Book_id = book_id;
	}
	public String getBook_Title() {
		return Book_Title;
	}
	public void setBook_Title(String book_Title) {
		Book_Title = book_Title;
	}
	public String getBook_Author() {
		return Book_Author;
	}
	public void setBook_Author(String book_Author) {
		Book_Author = book_Author;
	}
	public double getBook_price() {
		return Book_price;
	}
	public void setBook_price(double book_price) {
		Book_price = book_price;
	}
	@Override
	public String toString() {
		return "BookManagementSystem [Book_id=" + Book_id + ", Book_Title=" + Book_Title + ", Book_Author="
				+ Book_Author + ", Book_price=" + Book_price + "]";
	}
	
	

}
