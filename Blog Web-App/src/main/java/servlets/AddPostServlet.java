package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import entities.User;
import helper.ConnectionProvider;
import entities.Post;
import dao.PostDao;

@WebServlet("/addPostServlet")
public class AddPostServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public AddPostServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		
		//fetch data from post form
		int cid=Integer.parseInt(request.getParameter("cid"));
		String pTitle=request.getParameter("title");
		String pContent=request.getParameter("content");
		Part part=request.getPart("img");
		String img=part.getSubmittedFileName();
		
		//get user who is posting
		HttpSession s=request.getSession();
		User u=(User)s.getAttribute("currentuser");
		
		Post post = new Post(pTitle,pContent,img,null,cid,u.getId());
		try {
			PostDao dao=new PostDao(ConnectionProvider.getConnection());
			if(dao.savePost(post)) {
				//upload img of post to folder postimg
				String path=request.getServletContext().getRealPath("/")+"postimg"+File.separator+part.getSubmittedFileName();
				FileHelper.saveFile(part.getInputStream(), path);
				response.sendRedirect("profile.jsp");
			}else
			{
				out.println(" not posted");
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
