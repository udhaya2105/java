import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class Addition extends HttpServlet
{
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException{
		int a=10;
		int b=20;
		int res=a+b;
		PrintWriter printWriter=response.getWriter();
		printWriter.println("The result is :"+res);
	}

}
