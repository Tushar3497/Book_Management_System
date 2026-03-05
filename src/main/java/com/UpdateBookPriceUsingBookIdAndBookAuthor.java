package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateBookPriceUsingBookIdAndBookAuthor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String update="Update BookManagementSystem book Set book.Book_price=?1 Where book.Book_id=?2 And Book_Author=?3";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query=em.createQuery(update);
		System.out.println("Enter the Price to update");
		Double price =sc.nextDouble();
		query.setParameter(1, price);
		
		System.out.println("Enter the Book Id");
		int id =sc.nextInt();
		query.setParameter(2, id);
		
		System.out.println("Enter the Book Author");
		String Author =sc.next();
		query.setParameter(3, Author);
		int result=query.executeUpdate();
        if(result!=0) {
			System.out.println("Data Update");

        }else {
			System.out.println("Data not Update");

        }
		
		et.commit();
		em.close();
		
	}

}
