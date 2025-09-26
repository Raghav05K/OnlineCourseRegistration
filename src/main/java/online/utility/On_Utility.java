package online.utility;


import java.time.LocalDate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;




public class On_Utility {
	
	private On_Utility() {}
	
	public static SessionFactory factory;
	
	public static SessionFactory getSessionFactory() {
		if(factory==null) {
		factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		}
		return factory;
	}

}
