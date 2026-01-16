<%@page contentType="text/html; charset=UTF-8" %>
<%@page import="model.Task" %>
<%@page import="java.util.List" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>ToDo 一覧</title>
    <link rel="stylesheet" href="css/importance.css">
    <link rel="stylesheet" href="css/view.css">
</head>
<body>
    <div class="container">
        <% List<Task> list = (List<Task>) application.getAttribute("list");
            if(list != null) {
                for(int i = 0; i < list.size(); i++) {
                    Task t = list.get(i);
        %>
                    <div class="task-card">
                        <span class="importance-<%= t.getImportance() %>">
                            【<%= t.getImportance() %>】
                            <%= t.getTitle() %><br>
                        <div class="task-info">
                            期限：<%= t.getDeadline() %><br>
                            詳細：<%= t.getDetail() %><br>
                        </div>
                        <a href="deleteservlet?index=<%= i %>">削除</a>
                    </div>
        <% 
                }
            } else {
        %>
                <p>任務がありません。休憩してください</p>
        <%
            }
        %>
        <a href="deleteservlet">全削除</a><br>
        <a href="index.html">トップに戻る</a>
    </div>
</body>
</html>