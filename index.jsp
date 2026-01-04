<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.pollsbyclaude.model.Poll" %>
<%@ page import="java.util.List" %>
<%
    List<Poll> polls = (List<Poll>) request.getAttribute("polls");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>PollsByClaude - Liste des sondages</title>
  <link rel="stylesheet" href="/pollsbyclaude/static/styles.css">
</head>
<body>
  <div class="container">
    <h1>PollsByClaude</h1>
    <a class="btn" href="<%=request.getContextPath()%>/polls/create">Créer un sondage</a>
    <h2>Tous les sondages</h2>
    <c:if test="${not empty polls}">
    </c:if>
    <ul class="poll-list">
    <% if (polls != null && !polls.isEmpty()) {
        for (Poll p: polls) { %>
        <li>
            <strong><%=p.getQuestion()%></strong>
            <div class="actions">
                <a href="<%=request.getContextPath()%>/polls/view?id=<%=p.getId()%>">Voter</a> |
                <a href="<%=request.getContextPath()%>/polls/results?id=<%=p.getId()%>">Résultats</a>
                <form method="post" action="<%=request.getContextPath()%>/polls/delete" style="display:inline">
                  <input type="hidden" name="id" value="<%=p.getId()%>">
                  <button type="submit" class="link-like">Supprimer</button>
                </form>
            </div>
        </li>
    <%  }
     } else { %>
        <li>Aucun sondage disponible.</li>
    <% } %>
    </ul>
    <footer>
      <p>Projet: Application de sondages - pollsbyclaude</p>
    </footer>
  </div>
</body>
</html>
