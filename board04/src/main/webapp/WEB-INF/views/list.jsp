<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>게시판</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f5f7fa;
            margin: 0;
            padding: 20px;
        }
        h2 {
            text-align: center;
            margin-bottom: 30px;
            color: #333;
        }
        ul.board-list {
            list-style-type: none;
            padding: 0;
            max-width: 800px;
            margin: 0 auto;
        }
        ul.board-list li {
            background: #fff;
            margin-bottom: 15px;
            padding: 15px 20px;
            border-radius: 8px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.08);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        ul.board-list li a.title {
            font-size: 16px;
            font-weight: bold;
            color: #007bff;
            text-decoration: none;
        }
        ul.board-list li a.title:hover {
            text-decoration: underline;
        }
        ul.board-list li .meta {
            font-size: 0.85em;
            color: #666;
            margin-top: 5px;
            display: block;
        }
        .actions {
            margin-left: 15px;
        }
        .actions a, .actions button {
            background: none;
            border: none;
            cursor: pointer;
            font-size: 14px;
            color: #007bff;
            margin-left: 8px;
        }
        .actions button:hover,
        .actions a:hover {
            text-decoration: underline;
        }
        .footer-links {
            text-align: center;
            margin-top: 30px;
        }
        .footer-links a {
            margin: 0 10px;
            text-decoration: none;
            color: #007bff;
            font-weight: bold;
        }
        .footer-links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<h2>게시판 목록</h2>

<ul class="board-list">
  <c:forEach var="item" items="${boards}">
    <li>
      <div>
        <a href="/board/detail/${item.id}" class="title">${item.title}</a>
        <span class="meta">작성자: ${item.writer} | 작성일: ${item.createdAt}</span>
      </div>

      <c:if test="${not empty sessionScope.loginUser 
                     and sessionScope.loginUser.username == item.writer}">
        <div class="actions">
          <a href="/board/edit/${item.id}">수정</a>
          <form action="/board/delete/${item.id}" method="post"
                style="display:inline"
                onsubmit="return confirm('삭제하시겠습니까?');">
            <button type="submit">삭제</button>
          </form>
        </div>
      </c:if>
    </li>
  </c:forEach>
</ul>

<div class="footer-links">
  <a href="/board/write">글쓰기</a> | <a href="/">로그아웃</a>
</div>
</body>
</html>
