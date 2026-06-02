package servlet;

import dao.TaskDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

// Servlet jo URL "/delete" pe request handle karta hai
// Jab user delete button click kare to task delete hota hai
@WebServlet("/delete")
public class DeleteTaskServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        // URL se delete karne wale task ki ID nikaalte hain
        int id = Integer.parseInt(
                request.getParameter("id"));

        // Database se connection laalte hain
        TaskDAO dao = new TaskDAO();

        // ID se task ko database se delete karte hain
        dao.deleteTask(id);

        // Delete hone ke baad list page par redirect karte hain
        response.sendRedirect("list");
    }
}