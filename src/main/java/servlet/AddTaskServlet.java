package servlet;

import dao.TaskDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Task;

import java.io.IOException;

// Servlet jo URL "/add" pe request handle karta hai
// Jab user form submit karay to naya task add hota hai
@WebServlet("/add")
public class AddTaskServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // User se form se title input lete hain
        String title = request.getParameter("title");

        // Naya Task object banate hain
        Task task = new Task();
        task.setTitle(title);

        // TaskDAO se database connection laalte hain
        TaskDAO dao = new TaskDAO();
        // Database mein task add karte hain
        dao.addTask(task);

        // Task add hone ke baad list page par redirect karte hain
        response.sendRedirect("list");
    }
}