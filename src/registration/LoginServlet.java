package registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg1")
public class LoginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String user=req.getParameter("username");
		String pass=req.getParameter("password");
		String url="jdbc:mysql://localhost:3306/studapp";
		String driver="com.mysql.cj.jdbc.Driver";
		String user1="root";
		String pass1="root";
	try {  
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,user1,pass1);
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("select*from admin where username ='"+user+"'");
		    String userName="";
		    String password="";
			while(rs.next()) {
		    userName=rs.getString("username");
		       password=rs.getString("password");
			}
			if(user.equals(userName)&&pass.equals(password)){
			 RequestDispatcher rd = getServletConfig().getServletContext().getRequestDispatcher("/welcome.jsp");
					 rd.forward(req, resp);
			}
				
			else {
				req.setAttribute("msg","incorrect username or password");
				 RequestDispatcher rd = getServletConfig().getServletContext().getRequestDispatcher("/login.jsp");
				rd.forward(req, resp);	
			}
				
					
			
			} catch(ClassNotFoundException e) {
				e.printStackTrace();
			}catch(SQLException e) {
				e.printStackTrace();
			}
	    }
	}