package registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg3")
public class ListStudent  extends HttpServlet{
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url="jdbc:mysql://localhost:3306/studapp";
		String driver="com.mysql.cj.jdbc.Driver";
		String user1="root";
		String pass1="root";
		
	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,user1,pass1);
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("select * from Student_Register");
			ArrayList<Student> al=new ArrayList<Student>();
			while(rs.next()) {
				Student s=new Student(rs.getInt("Student_id"),rs.getString("Name"),rs.getInt("Age"),rs.getString("Phone_number"),rs.getString("email_id"));
				al.add(s);
			   }
			 req.setAttribute("i",al);
			 System.out.println(al);		
			 RequestDispatcher rd = getServletConfig().getServletContext().getRequestDispatcher("/List.jsp");
				rd.forward(req,resp);	
	           }catch(ClassNotFoundException e) {
					e.printStackTrace();
				}catch(SQLException e) {
					e.printStackTrace();
				}
		    }
}