<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.pollsbyclaude.model.Poll" %>
<%@ page import="com.pollsbyclaude.model.Option" %>
<%
    Poll poll = (Poll) request.getAttribute("poll");
    int total = 0;
    for (Option o: poll.getOptions()) total += o.getVotes();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Résultats - PollsByClaude</title>
  <link rel="stylesheet" href="/pollsbyclaude/static/styles.css">
</head>
<body>
  <div class="container">
    <h1>Résultats</h1>
    <h2><%=poll.getQuestion()%></h2>
    <ul class="results">
      <% for (Option o: poll.getOptions()) {
          int votes = o.getVotes();
          int pct = total==0?0:(int)((votes*100.0)/total);
      %>
          <li><strong><%=o.getText()%></strong> — <%=votes%> votes (<%=pct%>%)</li>
      <% } %>
    </ul>
    <p>Total votes: <%=total%></p>
    <a href="<%=request.getContextPath()%>/polls">Retour</a>
  </div>
</body>
</html>
