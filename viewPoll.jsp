<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.pollsbyclaude.model.Poll" %>
<%@ page import="com.pollsbyclaude.model.Option" %>
<%
    Poll poll = (Poll) request.getAttribute("poll");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Voter - PollsByClaude</title>
  <link rel="stylesheet" href="/pollsbyclaude/static/styles.css">
</head>
<body>
  <div class="container">
    <h1>Voter</h1>
    <h2><%=poll.getQuestion()%></h2>
    <form method="post" action="<%=request.getContextPath()%>/polls/vote">
      <input type="hidden" name="pollId" value="<%=poll.getId()%>">
      <ul class="options">
      <% for (Option o: poll.getOptions()) { %>
        <li>
          <label><input type="radio" name="optionId" value="<%=o.getId()%>" required> <%=o.getText()%></label>
        </li>
      <% } %>
      </ul>
      <button type="submit">Voter</button>
      <a href="<%=request.getContextPath()%>/polls">Retour</a>
    </form>
  </div>
</body>
</html>
