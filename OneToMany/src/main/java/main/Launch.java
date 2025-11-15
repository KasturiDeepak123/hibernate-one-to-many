package main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import model.Answer;
import model.Question;


public class Launch {

	public static void main(String[] args) {
		try(SessionFactory factory=new Configuration().configure().buildSessionFactory()){
			Session session=factory.openSession();
			Transaction tx=null;
			try {
				tx=session.beginTransaction();
				Question q1=new Question();
				q1.setQuestion_id(1);
				q1.setQuestion("What is Hibernate");
				Answer ans1=new Answer();
				ans1.setAnswer_id(100);
				ans1.setAnswer("It is an Orm Framework");
				Answer ans2=new Answer();
				ans2.setAnswer_id(101);
				ans2.setAnswer("It maps object from java to database");
				List<Answer> list=new ArrayList<>();
				list.add(ans1);
				list.add(ans2);
				q1.setAns(list);
				session.persist(q1);
				tx.commit();
				
			}
			catch(HibernateException e) {
				if(tx!=null) {
					tx.rollback();
				}
				e.printStackTrace();
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}
