package Controller;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet(name = "UserServlet", urlPatterns = {"/users"})
public class UserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "form":
                showForm(response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteUser(request, response);
                break;
            default:
                listUsers(response);
                break;
        }
    }

    private void showForm(HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><meta charset='UTF-8'><title>Add User</title></head><body>");
        out.println("<h2>Add New User</h2>");
        out.println("<form action='users?action=insert' method='post'>");
        out.println("Name: <input type='text' name='name'><br><br>");
        out.println("Password: <input type='password' name='password'><br><br>");
        out.println("Email: <input type='text' name='email'><br><br>");
        out.println("Country: <select name='country'>"
                + "<option>Vietnam</option>"
                + "<option>Lao</option>"
                + "<option>Capuchia</option>"
                + "<option>Japan</option>"
                + "<option>Korea</option>"
                + "<option>USA</option>"
                + "<option>China</option>"
                + "</select><br><br>");

        out.println("<input type='submit' value='Save'>");
        out.println("</form>");
        out.println("<br><a href='users?action=list'>View Users</a>");
        out.println("</body></html>");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        User u = userDAO.selectUser(id);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><meta charset='UTF-8'><title>Edit User</title></head><body>");
        out.println("<h2>Edit User</h2>");
        out.println("<form action='users?action=update' method='post'>");
        out.println("<input type='hidden' name='id' value='" + u.getId() + "'>");
        out.println("Name: <input type='text' name='name' value='" + u.getName() + "'><br><br>");
        out.println("Password: <input type='text' name='password' value='" + u.getPassword() + "'><br><br>");
        out.println("Email: <input type='text' name='email' value='" + u.getEmail() + "'><br><br>");
        out.println("Country: <input type='text' name='country' value='" + u.getCountry() + "'><br><br>");
        out.println("<input type='submit' value='Update'>");
        out.println("</form>");
        out.println("<br><a href='users?action=list'>Back to List</a>");
        out.println("</body></html>");
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        userDAO.deleteUser(id);
        response.sendRedirect("users?action=list");
    }

    private void listUsers(HttpServletResponse response) throws IOException {
        List<User> list = userDAO.selectAllUsers();
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><meta charset='UTF-8'><title>Users List</title></head><body>");
        out.println("<a href='users?action=form'>Add New User</a>");
        out.println("<h2>Users List</h2>");
        out.println("<table border='1' cellpadding='6'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Password</th><th>Email</th><th>Country</th><th>Action</th></tr>");
        for (User u : list) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getName() + "</td>");
            out.println("<td>" + u.getPassword() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getCountry() + "</td>");
            out.println("<td><a href='users?action=edit&id=" + u.getId() + "'>Edit</a> | "
                    + "<a href='users?action=delete&id=" + u.getId()
                    + "' onclick=\"return confirm('Delete this user?');\">Delete</a></td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }

        switch (action) {
            case "insert":
                insertUser(request, response);
                break;
            case "update":
                updateUser(request, response);
                break;
            default:
                response.sendRedirect("users?action=list");
        }
    }

    private void insertUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String country = request.getParameter("country");

        User newUser = new User(name, password, email, country);
        userDAO.insertUser(newUser);
        response.sendRedirect("users?action=list");
    }

    private void updateUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String country = request.getParameter("country");

        User user = new User(id, name, password, email, country);
        userDAO.updateUser(user);
        response.sendRedirect("users?action=list");
    }
}
