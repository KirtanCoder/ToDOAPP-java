# ToDo App - Java Web Application

A modern, feature-rich Todo application built with Java, Servlets, and MySQL. This application allows users to create, read, update, and delete tasks with an intuitive web interface.

## Features

- ✅ **Add Tasks** - Quickly add new tasks to your todo list
- ✅ **Edit Tasks** - Update task title and status anytime
- ✅ **Delete Tasks** - Remove completed or unwanted tasks
- ✅ **Task Status** - Track tasks as Pending, In Progress, or Completed
- ✅ **Responsive UI** - Works seamlessly on desktop and mobile devices
- ✅ **Modern Design** - Beautiful gradient interface with smooth animations
- ✅ **Database Persistent** - All tasks are saved in MySQL database

## Tech Stack

- **Backend**: Java, Jakarta Servlets, JDBC
- **Frontend**: JSP (Java Server Pages), HTML5, CSS3
- **Database**: MySQL
- **Build Tool**: Maven
- **Server**: Apache Tomcat

## Project Structure

```
TodoApp/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── dao/
│   │   │   │   └── TaskDAO.java          # Database operations
│   │   │   ├── model/
│   │   │   │   └── Task.java             # Task model class
│   │   │   ├── org/example/
│   │   │   │   └── Main.java             # Main entry point
│   │   │   ├── servlet/
│   │   │   │   ├── AddTaskServlet.java       # Handle task addition
│   │   │   │   ├── EditTaskServlet.java      # Handle task edit page
│   │   │   │   ├── UpdateTaskServlet.java    # Handle task updates
│   │   │   │   ├── DeleteTaskServlet.java    # Handle task deletion
│   │   │   │   └── ListTaskServlet.java      # Display all tasks
│   │   │   └── util/
│   │   │       └── DBConnection.java     # Database connection utility
│   │   └── webapp/
│   │       ├── index.jsp                 # Main task list page
│   │       ├── edit.jsp                  # Task edit form
│   │       └── css/
│   │           └── style.css             # Application styling
│   └── test/
│       └── java/                         # Test files
├── pom.xml                               # Maven configuration
└── README.md                             # This file
```

## Prerequisites

Before running the application, ensure you have:

- **Java Development Kit (JDK)** - Version 17 or higher
- **MySQL Server** - Version 5.7 or higher
- **Maven** - Version 3.6 or higher
- **Apache Tomcat** - Version 9.0 or higher
- **MySQL JDBC Driver** - (Included in pom.xml)

## Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/KirtanCoder/ToDOAPP-java.git
cd TodoApp
```

### 2. Create MySQL Database

```sql
CREATE DATABASE todo_db;
USE todo_db;

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    status VARCHAR(50) DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 3. Configure Database Connection

Edit `src/main/java/util/DBConnection.java` and update if needed:

```java
private static final String URL = "jdbc:mysql://localhost:3306/todo_db";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

### 4. Build the Project

```bash
mvn clean install
```

This will create a `.war` file in the `target` folder.

### 5. Deploy to Tomcat

- Copy the generated `.war` file from `target/` folder
- Paste it in `TOMCAT_HOME/webapps/` folder
- Start Tomcat server

### 6. Access the Application

Open your browser and navigate to:

```
http://localhost:8080/TodoApp-1.0-SNAPSHOT/list
```

## Usage

### Adding a Task

1. Enter task title in the input field
2. Click "Add Task" button
3. Task will appear in the list with "Pending" status

### Editing a Task

1. Click "Edit" button on any task
2. Update the task title and select new status
3. Click "Update Task" button
4. Changes will be saved to database

### Deleting a Task

1. Click "Delete" button on any task
2. Confirm the deletion in the popup
3. Task will be removed from database

### Changing Task Status

While editing a task, you can change status to:
- **Pending** - New or waiting task
- **In Progress** - Currently working on it
- **Completed** - Task is done

## Code Highlights

### TaskDAO - Database Operations

The `TaskDAO` class handles all database operations:

- `addTask(Task)` - Add new task to database
- `getAllTasks()` - Fetch all tasks
- `getTaskById(int)` - Get specific task
- `updateTask(Task)` - Update task details
- `deleteTask(int)` - Delete task

### Servlets - Request Handling

Each servlet handles specific URL endpoints:

| Servlet | URL | Method | Function |
|---------|-----|--------|----------|
| ListTaskServlet | `/list` | GET | Display all tasks |
| AddTaskServlet | `/add` | POST | Add new task |
| EditTaskServlet | `/edit` | GET | Show edit form |
| UpdateTaskServlet | `/update` | POST | Save edited task |
| DeleteTaskServlet | `/delete` | GET | Delete task |

### UI/UX Features

- **Gradient Background** - Modern purple gradient design
- **Card-based Layout** - Clean task organization
- **Status Badges** - Color-coded status indicators
- **Responsive Design** - Mobile-friendly interface
- **Smooth Animations** - Hover effects and transitions
- **Form Validation** - Client-side required field checking
- **Empty State** - Friendly message when no tasks exist

## Dependencies

All dependencies are defined in `pom.xml`:

- **jakarta.servlet-api** - For servlet support
- **mysql-connector-java** - MySQL JDBC driver
- **junit** - For unit testing

## Browser Compatibility

- Chrome (Latest)
- Firefox (Latest)
- Safari (Latest)
- Edge (Latest)

## Future Enhancements

- [ ] Add due dates for tasks
- [ ] Task categories/tags
- [ ] Priority levels
- [ ] Task search functionality
- [ ] User authentication
- [ ] Task reminders/notifications
- [ ] Dark mode theme
- [ ] Export tasks to PDF/CSV

## Common Issues & Troubleshooting

### Database Connection Error
- Check MySQL server is running
- Verify database credentials in `DBConnection.java`
- Ensure `todo_db` database exists

### Port Already in Use
- Change Tomcat port in `conf/server.xml`
- Or kill the process using port 8080

### Build Fails
- Clear maven cache: `mvn clean`
- Update maven: `mvn --version`
- Check Java version: `java -version`

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## Author

**Kirtan** - *Java Developer*

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Java Servlets documentation
- MySQL documentation
- Bootstrap for responsive design inspiration
- Community feedback and support

## Contact

For questions or suggestions, please reach out on GitHub.

---

**Happy Coding!** 🚀

Last Updated: June 2, 2026
