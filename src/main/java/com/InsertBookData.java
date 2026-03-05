package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertBookData {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		EntityManagerFactory emf =Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		BookManagementSystem Book_insert=new BookManagementSystem();
		System.out.println("Enter the Book Title");
		Book_insert.setBook_Title(sc.next());
		System.out.println("Enter the Book Author");
		sc.next();
		Book_insert.setBook_Author(sc.next());
		System.out.println("Enter the Book Price");
		Book_insert.setBook_price(sc.nextDouble());
		System.out.println(Book_insert);
		em.persist(Book_insert);
		et.commit();
		em.close();
	}

}
