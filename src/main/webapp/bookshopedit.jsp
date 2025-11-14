<%@page import="java.sql.Connection"%>
<%@page import="java.sql.DriverManager"%>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title></title> 
</head>
<body>

	<%
	int id = Integer.parseInt(request.getParameter("id"));
	String bookname = "";
	String bookedition ="";
	String bookprice ="";
	
	
	try{
	
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookshop", "root", "root");
	
	
	
	String query = "select * from bookdetails where id = ? ";
	
	 PreparedStatement ps = conn.prepareStatement(query);
	ps.setInt(1, id);
	out.print(id);
	 ResultSet rs =  ps.executeQuery();
	 
	 if(rs.next())
	 {
		bookname = rs.getString("bookname");
		bookedition =  rs.getString("bookedition");
		 bookprice =  rs.getString("bookprice");
		
		 
		 
	 }
	 
	
	}
	catch(Exception e)
	{
		out.print(e);
	}
	%>








<form action="bookshopedit" method="post">
id:<input type="text" name="id" value="<%= id%>" readonly><br>
Book Name:<input type="text" name="bookname" value="<%= bookname %>"> <br>
Book Edition:<input type="text" name="bookedition"   value="<%= bookedition %>">  <br>
Book Price:<input type="text" name="bookprice" value="<%= bookprice %>"   >   <br>

<input type="submit" value="Update"><br>




</form>


</body>
</html>