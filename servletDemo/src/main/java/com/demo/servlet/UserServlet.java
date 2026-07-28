package com.demo.servlet;

import java.io.IOException;
import java.util.List;

import com.demo.model.User;
import com.demo.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

	UserService userService = new UserService();

	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		Integer id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");

		if (id == null || name == null || email == null || mobile == null) {
//			return 400;
			resp.setStatus(400);
			resp.setContentType("application/json");
			resp.getWriter().write("{\r\n" + "    \"message\":\"some fields may empty!\"\r\n" + "}");
			return;
		}

		User user = new User(id, name, email, mobile);

		User createdUser = userService.createUser(user);

		resp.setStatus(201);
		resp.setContentType("application/json");
		resp.getWriter().write("{\r\n" + "    \"message\":\"User created succesfully!\"\r\n" + "}");

	}

	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String idParama = (req.getParameter("id"));

		if (idParama == null) {
//			return all;
			List<User> userList = userService.getAllUsers();
			resp.setStatus(200);
			resp.setContentType("application/json");
			resp.getWriter()
					.write(usersToJson(userList));
			return;
		}

		Integer id = Integer.parseInt(idParama);

		User user = userService.getUserById(id);

		if (user == null) {
			// user 400

			resp.setStatus(404);
			resp.setContentType("application/json");
			resp.getWriter().write("{\r\n" + "    \"message\":\"User not found!\"\r\n" + "}");
		}

		resp.setStatus(200);
		resp.setContentType("application/json");
		resp.getWriter()
				.write(userToJson(user));

//		return user;

	}

	@Override
	public void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Integer id = Integer.parseInt(req.getParameter("id"));
		
		User userReq = userService.getUserById(id);
		
		if(userReq == null) {
			resp.setStatus(404);
			resp.setContentType("application/json");
			resp.getWriter().write("{\r\n" + "    \"message\":\"User not found!\"\r\n" + "}");
			return;
		}
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");

		userReq.setName(name);
		userReq.setEmail(email);
		userReq.setMobile(mobile);
		
		
		userService.updateUser(id,userReq);
		resp.setStatus(200);
		resp.setContentType("application/json");
		resp.getWriter().write("{\r\n" + "    \"message\":\"User updated succesfully!\"\r\n" + "}");

		
		
	}

	@Override
	public void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		super.doDelete(req, resp);
	}

	public String userToJson(User user) {
		return "{\r\n"
				+ "    \"id\":"+user.getId()+",\r\n"
				+ "    \"name\":\""+user.getName()+"\",\r\n"
				+ "    \"email\":\""+user.getEmail()+",\r\n"
				+ "    \"mobile\":"+user.getMobile()+"\r\n"
				+ "}";
	}
	
	public String usersToJson(List<User> user) {
		
		StringBuilder builder = new  StringBuilder();
		
		builder.append("[");
		
		for(int i = 0; i <user.size();i++) {
			builder.append(userToJson(user.get(i)));
			
			if (i<user.size()-1) {
				builder.append(",");
			}
			
		}
		builder.append("]");
		
		return builder.toString();
		
		
		
		
		
	}
} 
