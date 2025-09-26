package online.crud;

import java.security.DrbgParameters.NextBytes;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import online.entity.Online;
import online.utility.On_Utility;

public class CRUD {
	
	public void add() {
		
		Online o=new Online();
		
		SessionFactory factory=On_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Name :");
		String s=sc.nextLine();
		o.setStdName(s);
		
		System.out.println("Enter Course Name :");
		String c=sc.nextLine();
		o.setCourceName(c);
		
		System.out.println("Enter Fees :");
		Double f=sc.nextDouble();
		o.setFees(f);
		
	
		o.setRegiDate(LocalDate.now());
		
		session.persist(o);
		transaction.commit();
		session.close();
		
	}
	
	public void getAll() {
		Online o=new Online();
		
		SessionFactory factory=On_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		
		List<Online> oo=session.createQuery("select a from Online a",Online.class).getResultList();
		oo.stream().forEach(k->System.out.println(k));
		
		transaction.commit();
	    session.close();
	}
	
	public void update() {

		Online o=new Online();
		
		SessionFactory factory=On_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id to update Fees");
		int n=sc.nextInt();
		Online oo=session.find(Online.class, n);
		
		System.out.println("Enter the Updated Fees Amount");
		int n1=sc.nextInt();
		oo.setFees(n1);
		
		session.persist(oo);
		transaction.commit();
		session.close();
		
	}
	
	public void delete() {
		Online o=new Online();
		
		SessionFactory factory=On_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id to delete :");
		int i=sc.nextInt();
		
		Online oo=session.find(Online.class, i);
		
		session.remove(oo);
		
		transaction.commit();
		session.close();
		
		
	}

}
