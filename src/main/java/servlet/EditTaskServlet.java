package servlet;

import dao.TaskDAO;
import model.Task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

// Servlet jo URL "/edit" pe request handle karta hai
// Jab user edit button click kare to edit form dikhta hai
@WebServlet("/edit")
public class EditTaskServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // URL se task ki ID nikaalte hain (id parameter)
        int id = Integer.parseInt(
                request.getParameter("id"));

        // Database se connection laalte hain
        TaskDAO dao = new TaskDAO();

        // ID se task ki details database se fetch karte hain
        Task task = dao.getTaskById(id);

        // Task ko request mein set karte hain taaki JSP page access kar sake
        request.setAttribute("task", task);

        // edit.jsp page ko forward karte hain task details ke saath
        request.getRequestDispatcher("edit.jsp")
                .forward(request, response);
    }
}
