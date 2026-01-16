import model.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletContext;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/createservlet")
public class CreateServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String title = req.getParameter("title");
        String importance = req.getParameter("importance");
        String detail = req.getParameter("detail");
        String deadLine = req.getParameter("deadline");
        Task task = new Task();
        task.setTitle(title);
        task.setImportance(importance);
        task.setDetail(detail);
        task.setDeadline(deadLine);
        ServletContext sc = this.getServletContext();
        List<Task> list = (List<Task>) sc.getAttribute("list");
        if(list == null) {
            list = new ArrayList<>();
        }
        list.add(task);
        sc.setAttribute("list",list);
        req.getRequestDispatcher("/success.html").forward(req,res);
    }
}