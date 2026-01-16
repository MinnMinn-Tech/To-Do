import model.Task;
import java.util.List;
import java.io.IOException;
import jakarta.servlet.ServletContext;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteservlet")
public class DeleteServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        ServletContext sc = this.getServletContext();
        List<Task> list = (List<Task>) sc.getAttribute("list");
        String s = req.getParameter("index");
        if(list != null) {
            if(s != null) {
                int i = Integer.parseInt(s);
                list.remove(i);
            } else {
                sc.removeAttribute("list");
            }
        }
        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);
        req.getRequestDispatcher("/finish.html").forward(req,res);
    }
}