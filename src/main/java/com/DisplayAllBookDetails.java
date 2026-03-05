package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayAllBookDetails {

	public static void main(String[] args) {
		String select="Select book from BookManagementSystem book ";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(select);

		List<BookManagementSystem> list_book=query.getResultList();
		for(BookManagementSystem e:list_book) {
			System.out.println(e);
		}
		et.commit();
		em.close();
	}

}
