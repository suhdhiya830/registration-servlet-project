package registration;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg2")
public class AddStudentDetails extends HttpServlet{
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("i");
        int id=Integer.parseInt(req.getParameter("studentid"));
		System.out.print(id);
		String studentName =req.getParameter("studentname");
		int age=Integer.parseInt(req.getParameter("age"));
		String phoneNumber=String.valueOf(req.getParameter("phonenumber"));
		String emailId=req.getParameter("emailid");
		
		String url="jdbc:mysql://localhost:3306/studapp";
		String driver="com.mysql.cj.jdbc.Driver";
		String user1="root";
		String pass1="root";
		
	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,user1,pass1);
			Statement st=con.createStatement();
		    st.executeUpdate("insert into Student_Register(Student_id,Name,Age,Phone_number,email_id) values("+id+",'"+studentName+"',"+age+","+phoneNumber+",'"+emailId+"')");
			st.close();          
			con.close();
			req.setAttribute("m","saved successfully");
				 RequestDispatcher rd = getServletConfig().getServletContext().getRequestDispatcher("/admindetails.jsp");
				rd.forward(req, resp);
	   }
	      catch(ClassNotFoundException e) {
		       e.printStackTrace();
	       }catch(SQLException e) {
		       e.printStackTrace();
	 }
	}
}
