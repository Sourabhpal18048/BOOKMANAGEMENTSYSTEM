package SERVLET;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/booklistservlet")

public class Booklistservlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		out.println("<h1>BOOK LIST");
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookshop", "root", "root");
			String query = "select * from bookdetails ";
			PreparedStatement stmt = conn.prepareStatement(query);
			ResultSet rs = stmt.executeQuery();
			
			out.print("<table style = 'border: 2px solid black'  border-collapse: collapse; width: 70%; margin: auto;  >");
			out.print("<tr><th>id</th><th>Bookname</th><th>Book edition</th><th>Book price</th><th>EDIT ROW</th><th>DELETE</th></tr>");
			out.print("<style>");
			out.print("th, td { border: 1px solid black; padding: 8px; text-align: center; }");
			out.print("th { background-color: #f2f2f2; }");
			out.print("</style>");
			
			while(rs.next())
			{
				int id = rs.getInt("id");
				String bookname = rs.getString("bookname");
				String bookedition = rs.getString("bookedition");
				String bookprice = rs.getString("bookprice");
				
			    out.print("<tr>");
			    out.print("<td>" + id + "</td>"); 
			    out.print("<td>" + bookname + "</td>");
			    out.print("<td>" + bookedition + "</td>");
			    out.print("<td>" + bookprice + "</td>");
			    out.print("<td><a href='bookshopedit.jsp?id=" + id + "&bookname=" + bookname.trim() + "&bookedition=" + bookedition.trim() + "&bookprice=" + bookprice.trim() + "'><button type='submit'>Edit</button></a></td>");
			    out.print("<td><a href='Booklistdeleteservlet?id="+id+"'><button type='submit'>DELETE</button></a></td>");
			    out.print("</tr>");
				
			}
			
			out.print("</table>");
			out.print("<a href = 'bookshop.html'>Home</a>");

			
			
		} catch (ClassNotFoundException e) {
			
			System.out.println("problem in "+e);
			
			
		} catch (SQLException e) {
			System.out.println(e);
		}
		
		
	
		
		
		
		
	}

}
