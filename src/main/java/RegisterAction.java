
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.model.DAO;
import com.model.Data;

@WebServlet("/RegisterAction")
public class RegisterAction extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out=response.getWriter();
		try {
			String uid=request.getParameter("uid");
			Long userId=Long.parseLong(uid);
			String password=request.getParameter("pa");
			String fullName=request.getParameter("fn");
			String email=request.getParameter("em");
			String phno=request.getParameter("phno");
			Long phoneNo=Long.parseLong(phno);
			String gender=request.getParameter("gn");	
			
			Data d=new Data();
			d.setUserId(userId);
			d.setPassword(password);
			d.setFullName(fullName);
			d.setEmail(email);
			d.setPhoneNo(phoneNo);
			d.setGender(gender);
			
			//out.print( d.getUserId());
			
			int res=DAO.insert(d);
			
			if(res>0) {
				
				out.println("<html> <center>");
				RequestDispatcher rd=request.getRequestDispatcher("Register.html");
				rd.include(request, response);
				
				out.println("<h2 style='color: green;'>Account is created Successfully</h2>");
				out.println("</center></html>");
			}else {
				//response.sendRedirect("Register.html?msg='invalid'");
				out.println("Enter the Valid Details");
			}
			
			
		} catch (Exception e) {
				e.printStackTrace();
				out.println("<html> <center>");
				RequestDispatcher rd=request.getRequestDispatcher("Register.html");
				rd.include(request, response);
				
				out.println("<h2 style='color: red;'>Something Went Wrong</h2>");
				out.println("</center></html>");
		}
		
		
	}

}
