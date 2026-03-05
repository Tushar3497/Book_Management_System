package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayBookDetailUsingBookTitle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String select="Select book from BookManagementSystem book where book.Book_Title=?1 ";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(select);
		System.out.println("Enter the Book Title");
		String Title =sc.next();
		query.setParameter(1, Title);
		try {
		BookManagementSystem book=(BookManagementSystem) query.getSingleResult();
		System.out.println(book);}
		catch(Exception e){
			System.out.println("No data found");
		}
		et.commit();
		em.close();
	}

}
