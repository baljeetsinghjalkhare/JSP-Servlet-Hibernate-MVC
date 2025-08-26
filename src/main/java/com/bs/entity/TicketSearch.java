package com.bs.entity;
import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//Controller
import com.bs.TicketService;


//Controller layer
public class TicketSearch extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		//read the request
		int id=Integer.parseInt(request.getParameter("t1"));
		
		
		//process the request(fetch using jdbc/hibernate)
		
		TicketService ts=new TicketService();
		Ticket tk=ts.findById(id);
		
		request.setAttribute("tk", tk);
		
		
		//forward the request view
		RequestDispatcher rd=request.getRequestDispatcher("details.jsp");
		rd.forward(request,response);
		
		
		
		
		
		
		
		
//		Configuration config=new Configuration().configure();
//		SessionFactory sf=config.buildSessionFactory();
//		Session ss=sf.openSession();
//		Transaction tr=ss.beginTransaction();
//		Ticket tk=ss.get(Ticket.class, id);
//		tr.commit();
//		ss.close();
		
		//provide the response
//		PrintWriter out=response.getWriter();
//		out.println("Ticket details:.....");
//		out.println("Ticket code:"+ tk.getTcode());
//		out.println("Ticket Name:"+ tk.getText());
//		out.println("Ticket Date:"+ tk.getRaiseDate());
//		out.close();
	}

}
