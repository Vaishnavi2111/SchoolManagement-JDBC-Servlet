package schoolapplication.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import schoolapplication.entity.Student;
import schoolapplication.service.StudentService;

@WebServlet("/registerstudent")
public class Register extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		int age = Integer.parseInt(req.getParameter("age"));
		
		Student student = new Student();
		student.setId(id);
		student.setName(name);
		student.setAge(age);
		
		StudentService service = new StudentService();
		int res = service.save(student);
		
		if(res != 0) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("index.jsp");
			dispatcher.forward(req, resp);
		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("register.jsp");
			dispatcher.include(req, resp);
		}
	}
}
