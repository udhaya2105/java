import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/addd")
public class Calculator extends HttpServlet{
	public void doPost(HttpServletRequest request,HttpServletResponse response)throws IOException {
		int a=Integer.parseInt(request.getParameter("num1"));
		int b=Integer.parseInt(request.getParameter("num2"));
	    String op=request.getParameter("operation");
	    int res=0;
		
		if(op.equals("add")) {
			res=a+b;
		}
		if(op.equals("sub")) {
			res=a-b;
		}
		if(op.equals("mul")) {
			res=a*b;
		}
		if(op.equals("div")) {
			res=a/b;
		}
		PrintWriter printwriter=response.getWriter();
		printwriter.println("the result is:"+res);
		
		
	}

}
