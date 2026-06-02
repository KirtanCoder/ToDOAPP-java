package servlet;

import dao.TaskDAO;
import model.Task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

// Servlet jo URL "/update" pe request handle karta hai
// Jab user edit form submit karay to task update hota hai
@WebServlet("/update")
public class UpdateTaskServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Edit form se task ID nikaalte hain
        int id = Integer.parseInt(
                request.getParameter("id"));

        // Form se updated title aur status nikaalte hain
        String title = request.getParameter("title");
        String status = request.getParameter("status");

        // Task object banate hain updated values ke saath
        Task task = new Task();
        task.setId(id);
        task.setTitle(title);
        task.setStatus(status);

        // Database mein task ko update karte hain
        TaskDAO dao = new TaskDAO();
        dao.updateTask(task);

        // Update hone ke baad list page par redirect karte hain
        response.sendRedirect("list");
    }
}
