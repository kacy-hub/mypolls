package com.pollsbyclaude.servlet;

import com.pollsbyclaude.model.Poll;
import com.pollsbyclaude.storage.PollRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="ResultsServlet", urlPatterns = {"/polls/results"})
public class ResultsServlet extends HttpServlet {
    private final PollRepository repo = PollRepository.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idS = req.getParameter("id");
        if (idS == null) { resp.sendRedirect(req.getContextPath() + "/polls"); return; }
        try {
            int id = Integer.parseInt(idS);
            Poll p = repo.getPoll(id);
            if (p == null) { resp.sendRedirect(req.getContextPath() + "/polls"); return; }
            req.setAttribute("poll", p);
            req.getRequestDispatcher("/WEB-INF/views/results.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/polls");
        }
    }
}
