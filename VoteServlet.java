package com.pollsbyclaude.servlet;

import com.pollsbyclaude.storage.PollRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="VoteServlet", urlPatterns = {"/polls/vote"})
public class VoteServlet extends HttpServlet {
    private final PollRepository repo = PollRepository.getInstance();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pollIdS = req.getParameter("pollId");
        String optionIdS = req.getParameter("optionId");
        try {
            int pollId = Integer.parseInt(pollIdS);
            int optionId = Integer.parseInt(optionIdS);
            repo.vote(pollId, optionId);
        } catch (Exception ignore) { }
        resp.sendRedirect(req.getContextPath() + "/polls/results?id=" + pollIdS);
    }
}
