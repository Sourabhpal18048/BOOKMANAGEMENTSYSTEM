package SERVLET;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/bookshopedit")

public class Bookshopeditservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
	 	int id = Integer.parseInt(req.getParameter("id"));
		String bookname = req.getParameter("bookname");
		String bookedition = req.getParameter("bookedition");
		String bookprice = req.getParameter("bookprice");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookshop", "root", "root");
			String query = "update  bookdetails set bookname=?, bookedition =?,bookprice =? where id = ? ";
			PreparedStatement stmt = conn.prepareStatement(query);
			
			
		
			stmt.setString(1, bookname);
			stmt.setString(2, bookedition);
			stmt.setString(3, bookprice);
			stmt.setInt(4, id);
			
			
			
			
			int row = stmt.executeUpdate();
			System.out.println(row);
			if(row>0)
			{
			
				out.print("data update succesfully");
				
			}else {
				out.print("data not update something went wrong ");
				
			}
			
			
			
		} catch (ClassNotFoundException e) {
			out.print(e);
		} catch (SQLException e) {
		out.print(e);
		}
		
		
		
	}
	
	
	
	
	
	

}
