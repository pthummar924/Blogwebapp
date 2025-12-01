<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="entities.Message"%>
     <%@include file="header.jsp" %>
    <%@include file="navbar.jsp" %>
    <%@page import="java.sql.*" %>
    <%@page import="helper.ConnectionProvider"%>
    <%
    	Message msg=(Message)session.getAttribute("msg");
    
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
	<div class="container " style="margin:50px;">
		<div class="row justify-content-center " >
			<div class="col-md-6">
				<div class="card primary-background1" >
					<div class="card-header text-black">
						<p><span class="fa fa-user-plus"></span> Login here</p>
						<%if(msg!=null)
						  	{
						  %>
						  <div class="alert <%=msg.getCssclass() %>" role="alert">
						  		<%=msg.getContent() %>
							</div>
							<%
								session.removeAttribute("msg");
						  		}
							%>
					</div>
					<div class="card-body text-white">
						<form action="LoginServlet" method="post" >
							  <div class="form-group">
							    <label for="exampleInputEmail1">Email address</label>
							    <input type="email" name="email" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter email">
							    
							  </div>
							  <div class="form-group">
							    <label for="exampleInputPassword1">Password</label>
							    <input type="password" name="password" class="form-control" id="exampleInputPassword1" placeholder="Password">
							  </div>
							  
							 <div class="text-center">
							  <button type="submit" class="btn btn-dark  ">Submit</button>
							  </div>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
	<%@include file="footer.jsp" %>
</body>
</html>