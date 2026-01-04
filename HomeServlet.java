package com.pollsbyclaude.servlet;

import com.pollsbyclaude.storage.PollRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="HomeServlet", urlPatterns = {"/" , "/polls"})
public class HomeServlet extends HttpServlet {
    private final PollRepository repo = PollRepository.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("polls", repo.listPolls());
        req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req, resp);
    }
}
