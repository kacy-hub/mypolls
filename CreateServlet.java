package com.pollsbyclaude.servlet;

import com.pollsbyclaude.storage.PollRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet(name="CreateServlet", urlPatterns = {"/polls/create"})
public class CreateServlet extends HttpServlet {
    private final PollRepository repo = PollRepository.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String question = req.getParameter("question");
        String[] opts = req.getParameterValues("option");
        List<String> list = new ArrayList<>();
        if (opts != null) {
            for (String o: opts) if (!o.trim().isEmpty()) list.add(o.trim());
        }
        if (question == null || question.trim().isEmpty() || list.size() < 2) {
            req.setAttribute("error", "Question et au moins 2 options requises.");
            req.getRequestDispatcher("/WEB-INF/views/create.jsp").forward(req, resp);
            return;
        }
        repo.createPoll(question.trim(), list);
        resp.sendRedirect(req.getContextPath() + "/polls");
    }
}
