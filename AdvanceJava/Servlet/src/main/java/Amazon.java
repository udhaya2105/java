import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/details")
public class Amazon extends HttpServlet{
	public void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException{
	String name=request.getParameter("n1");
	String email=request.getParameter("e1");
	String price=request.getParameter("p1");
	PrintWriter printWriter=response.getWriter();
	printWriter.println("<table border=2 cellpadding=5 cellspacing=5>");
	printWriter.println("<tr>");
	printWriter.println("<th colspan=3>");
	printWriter.println("Employee Details");
	printWriter.println("</th>");
	printWriter.println("</tr>");
	printWriter.println("<tr>");
	printWriter.println("<th>");
	printWriter.println("Name");
	printWriter.println("</th>");
	printWriter.println("<th>");
	printWriter.println("Email");
	printWriter.println("</th>");
	printWriter.println("<th>");
	printWriter.println("Salary");
	printWriter.println("</th>");
	printWriter.println("</tr>");
	printWriter.println("<tr>");
	printWriter.println("<td>");
	printWriter.println(name);
	printWriter.println("</td>");
	printWriter.println("<td>");
	printWriter.println(email);
	printWriter.println("</td>");
	printWriter.println("<td>");
	printWriter.println(price);
	printWriter.println("</td>");
	

}
}
