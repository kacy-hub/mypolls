package com.pollsbyclaude.servlet;

import com.pollsbyclaude.storage.PollRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="DeleteServlet", urlPatterns = {"/polls/delete"})
public class DeleteServlet extends HttpServlet {
    private final PollRepository repo = PollRepository.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idS = req.getParameter("id");
        try {
            int id = Integer.parseInt(idS);
            repo.deletePoll(id);
        } catch (Exception ignore) {}
        resp.sendRedirect(req.getContextPath() + "/polls");
    }
}
