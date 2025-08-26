package com.bs;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.bs.entity.Ticket;

public class TicketDAO {
private SessionFactory sf;
	public TicketDAO()
	{
		Configuration config=new Configuration().configure();
	    sf=config.buildSessionFactory();
	}
	public Ticket findById(int id)
	{
		Session ss=sf.openSession();
		Ticket tk=ss.get(Ticket.class,id);
		return tk;
	}
	
	
	
}
