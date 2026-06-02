package servlet;

import dao.TaskDAO;
import model.Task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

// Servlet jo URL "/list" pe request handle karta hai
// Jab app start ho ya list page reload ho to saare tasks display hote hain
@WebServlet("/list")
public class ListTaskServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Database se connection laalte hain
        TaskDAO dao = new TaskDAO();

        // Database se saare tasks fetch karte hain
        List<Task> tasks = dao.getAllTasks();

        // Tasks ko request mein set karte hain taaki JSP page access kar sake
        request.setAttribute("tasks", tasks);

        // index.jsp page ko forward karte hain tasks ke saath
        request.getRequestDispatcher("index.jsp")
                .forward(request, response);
    }
}