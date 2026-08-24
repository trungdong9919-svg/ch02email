package murach.email;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import murach.business.User;
import murach.data.UserDB;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.html";

        // Lấy hành động (action) từ request
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        // Xử lý luồng theo action
        if (action.equals("join")) {
            url = "/index.html";
        }
        else if (action.equals("add")) {
            // Lấy tham số người dùng nhập
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // Tạo đối tượng User và ghi dữ liệu
            User user = new User(firstName, lastName, email);
            UserDB.insert(user);

            // Gán đối tượng user vào request scope để JSP hiển thị
            request.setAttribute("user", user);
            url = "/thanks.jsp";
        }

        // Chuyển hướng tiếp nhận đến view
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}