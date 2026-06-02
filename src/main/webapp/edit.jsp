<%@ page import="model.Task" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title> Todo App</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">
    <a href="list" class="btn-back">Back to Tasks</a>

    <h1>Edit Task</h1>

    <%
        Task task = (Task) request.getAttribute("task");
        if (task != null) {
    %>

    <form action="update" method="post">
        <input type="hidden" name="id" value="<%= task.getId() %>">

        <div class="form-group">
            <input
                    type="text"
                    name="title"
                    value="<%= task.getTitle() %>"
                    placeholder="Task title"
                    required>
        </div>

        <div class="form-group">
            <select name="status" required>
                <option value="Pending" <%= "Pending".equals(task.getStatus()) ? "selected" : "" %>>Pending</option>
                <option value="Completed" <%= "Completed".equals(task.getStatus()) ? "selected" : "" %>>Completed</option>
                <option value="In Progress" <%= "In Progress".equals(task.getStatus()) ? "selected" : "" %>>In Progress</option>
            </select>
        </div>

        <div class="form-group">
            <button type="submit" class="btn-update">Update Task</button>
        </div>
    </form>

    <%
    } else {
    %>

    <div class="empty-state">
        <p>Task not found. <a href="list">Go back to tasks.</a></p>
    </div>

    <%
        }
    %>

</div>

</body>
</html>
