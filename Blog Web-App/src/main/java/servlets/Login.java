package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import helper.ConnectionProvider;
import dao.UserDao;
import entities.Message;
import entities.User;

@WebServlet("/LoginServlet")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Login() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("</head>");
		out.println("<body>");
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try {
			UserDao dao = new UserDao(ConnectionProvider.getConnection());
			User u2 = dao.getUserByEmailAndPassword(email, password);
			if(u2 == null) {
				Message msg = new Message("Invalid Details","error","alert-danger");
				HttpSession s=request.getSession();
				s.setAttribute("msg",msg);
				response.sendRedirect("login.jsp");
			}
			else {
				HttpSession s=request.getSession();
				s.setAttribute("currentuser", u2);
				response.sendRedirect("Profile.jsp");
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		out.println("</body>");
		out.println("</html>");
	}

}
