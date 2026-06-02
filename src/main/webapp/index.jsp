<%@ page import="java.util.*" %>
<%@ page import="model.Task" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Todo App</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <h1>My Tasks</h1>

    <!-- Add Task Form -->
    <form action="add" method="post" class="form-group">
        <input
                type="text"
                name="title"
                placeholder="Add a new task..."
                required>
        <button type="submit" class="btn-primary">Add Task</button>
    </form>

    <hr>

    <!-- Tasks List -->
    <h2>Your Tasks</h2>

    <%
        List<Task> tasks = (List<Task>) request.getAttribute("tasks");

        if (tasks != null && !tasks.isEmpty()) {
    %>

    <div class="task-list">
        <%
            for (Task task : tasks) {
        %>

        <div class="task-item">
            <div class="task-content">
                <span class="task-title"><%= task.getTitle() %></span>
                <span class="task-status <%= task.getStatus().toLowerCase() %>">
                    <%= task.getStatus() %>
                </span>
            </div>
            <div class="task-actions">
                <a href="edit?id=<%= task.getId() %>" class="btn-edit"> Edit</a>
                <a href="delete?id=<%= task.getId() %>" class="btn-delete" onclick="return confirm('Delete this task?');">Delete</a>
            </div>
        </div>

        <%
            }
        %>
    </div>

    <%
    } else {
    %>

    <div class="empty-state">
        <p>No tasks yet. Add one to get started!</p>
    </div>

    <%
        }
    %>

</div>

</body>
</html>