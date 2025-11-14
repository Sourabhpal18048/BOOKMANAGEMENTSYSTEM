package SERVLET;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/bookservlet")

public class bookshopservlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String bookname = req.getParameter("bookname");
		String bookedition = req.getParameter("bookedition");
		String bookprice = req.getParameter("bookprice");
		
		
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookshop", "root", "root");
			
			String query = "insert into bookdetails(bookname,bookedition,bookprice) values (?,?,?)";
			
			PreparedStatement pstmt = conn.prepareStatement(query);
		
			pstmt.setString(1, bookname);
			pstmt.setString(2, bookedition);
			pstmt.setString(3, bookprice);
			
			int rows = pstmt.executeUpdate();
			if(rows>0)
			{
				out.print("<h1>Book Registration Succesfully</h1>");
//				out.print("<form action = 'booklistservlet' method='get'>");
				out.println("<a href='booklistservlet'>See book list</a>");
				out.print("<a href='bookshop.html'>Home</a>");
//				out.print("</form>");
				
				
				
				
				
				
				
			}
			else
			{
				out.print("<h1>Registration failed</h1>");
				RequestDispatcher rd = req.getRequestDispatcher("bookshop.html");
				rd.include(req, resp);
				
				
			}
			
			
			
			
			
			
		} catch (ClassNotFoundException e) {
		
			System.out.println("problem occur in  " + e);
			
			
			
		} catch (SQLException e) {
			System.out.println("problem occur in " +e);
			
		}
		
	
		
		
	}
	
	
	

}
