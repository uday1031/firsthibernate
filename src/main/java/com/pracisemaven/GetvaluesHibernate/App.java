package com.pracisemaven.GetvaluesHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App {
    public static void main(String[] args) {
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernateone.cfg.xml");
    	SessionFactory sf = cfg.buildSessionFactory();
    	Session ses=sf.openSession();
    	Transaction tr= ses.beginTransaction();
    	Student st = ses.get(Student.class, 1);
    	System.out.println(st);
    	tr.commit();
    	ses.close();
    	sf.close();
    	
    }
}
