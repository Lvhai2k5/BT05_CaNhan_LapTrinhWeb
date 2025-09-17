package com.example.app.servlet;

import com.example.app.dao.UserDao;
import com.example.app.dao.UserDaoImpl;
import com.example.app.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/profile")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,    // 1MB
    maxFileSize = 5 * 1024 * 1024,      // 5MB
    maxRequestSize = 10 * 1024 * 1024   // 10MB
)
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = (String) req.getSession().getAttribute("username");
        if (username == null) {
            username = "Vui long nhap ten tk";
            req.getSession().setAttribute("username", username);

            User existing = userDao.findByUsername(username);
            if (existing == null) {
                User u = new User (username, "Vui long ho ten", "Vui long mat khau", null);
                userDao.saveOrUpdate(u);
            }
        }
        User u = userDao.findByUsername(username);
        req.setAttribute("user", u);
        req.getRequestDispatcher("/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = (String) req.getSession().getAttribute("username");
        if (username == null) {
            resp.sendRedirect(req.getContextPath() + "/profile");
            return;
        }

        User user = userDao.findByUsername(username);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/profile");
            return;
        }

        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");

        Part filePart = req.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            String uploadsPath = req.getServletContext().getRealPath("/uploads");
            File uploadsDir = new File(uploadsPath);
            if (!uploadsDir.exists()) uploadsDir.mkdirs();

            String submitted = filePart.getSubmittedFileName();
            String ext = "";
            int i = submitted.lastIndexOf('.');
            if (i >= 0) ext = submitted.substring(i);
            String newName = UUID.randomUUID().toString() + ext;

            File file = new File(uploadsDir, newName);
            filePart.write(file.getAbsolutePath());

            user.setImagePath("uploads/" + newName);
        }

        user.setFullname(fullname);
        user.setPhone(phone);

        userDao.saveOrUpdate(user);

        req.setAttribute("message", "Cập nhật thành công!");
        req.setAttribute("user", user);
        req.getRequestDispatcher("/views/profile.jsp").forward(req, resp);
    }
}
