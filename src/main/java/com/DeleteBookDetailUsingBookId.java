package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteBookDetailUsingBookId {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String Delete ="Delete BookManagementSystem book where book.Book_id=?1";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query query =em.createQuery(Delete);
		System.out.println("Enter the Book Id");
		int id=sc.nextInt();
		query.setParameter(1, id);
		int result=query.executeUpdate();
		if(result!=0) {
			System.out.println("Data Update");
		}else {
			System.out.println("Data not updated");
		}
		et.commit();
		em.close();
	}

}
