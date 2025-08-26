package com.bs;

import com.bs.entity.Ticket;

// Service Class for Processing the request

public class TicketService {
	
	private TicketDAO td;
	public TicketService() {
	    this.td = new TicketDAO();  	
	    }

	public void save(Ticket ticket)
	{
		//insert data
	}
	
	public void update(Ticket ticket)
	{
		//change here
	}
	
	public Ticket findById(int id)
	{
		return td.findById(id);
	}
	
	public Ticket FindAll()
	{
		return null;
	}
	
	public void delete(int id)
	{
		//delete code
	}
	
	public void deleteAll()
	{
		//Code for delete All
	}
}
