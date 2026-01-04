<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Créer un sondage - PollsByClaude</title>
  <link rel="stylesheet" href="/pollsbyclaude/static/styles.css">
</head>
<body>
  <div class="container">
    <h1>Créer un sondage</h1>
    <c:if test="${not empty error}">
        <div class="error"><%=request.getAttribute("error")%></div>
    </c:if>
    <form method="post" action="">
      <label>Question:</label><br>
      <input type="text" name="question" style="width:100%" required><br><br>
      <label>Options (au moins 2) :</label><br>
      <input type="text" name="option" required><br>
      <input type="text" name="option" required><br>
      <input type="text" name="option"><br>
      <input type="text" name="option"><br>
      <p>
        <button type="submit">Créer</button>
        <a href="<%=request.getContextPath()%>/polls">Annuler</a>
      </p>
    </form>
  </div>
</body>
</html>
