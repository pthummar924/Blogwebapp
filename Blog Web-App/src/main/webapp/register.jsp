<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@include file="header.jsp" %>
    <%@include file="navbar.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>
<body>
	<div class="container " style="margin:50px;">
		<div class="row justify-content-center " >
			<div class="col-md-6">
				<div class="card primary-background1" >
					<div class="card-header text-black">
						<p><span class="fa fa-user-plus"></span> Register here</p>
					</div>
					<div class="card-body text-white">
						<form action="RegisterServlet" method="post" >
							  <div class="form-group">
							    <label for="exampleInputEmail1">Username</label>
							    <input type="text" name="name" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter name" required>
							    
							  </div>
							  <div class="form-group">
							    <label for="exampleInputEmail1">mobile</label>
							    <input type="text" name="mobile" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter mobile" required>
							    
							  </div>
							  <div class="form-group">
							    <label for="exampleInputEmail1">Email address</label>
							    <input type="email" name="email" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter email" required>
							    
							  </div>
							  <div class="form-group">
							    <label for="exampleInputPassword1">Password</label>
							    <input type="password" name="password" class="form-control" id="exampleInputPassword1" placeholder="Password" required>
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