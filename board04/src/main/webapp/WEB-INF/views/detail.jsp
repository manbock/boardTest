<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <title>게시글 상세</title>
  <style>
    body {
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background-color: #f5f7fa;
      display: flex;
      justify-content: center;
      align-items: flex-start;
      padding: 50px 20px;
      margin: 0;
    }
    .detail-container {
      background: #fff;
      padding: 30px 40px;
      border-radius: 10px;
      box-shadow: 0 4px 20px rgba(0,0,0,0.1);
      width: 700px;
    }
    .detail-container h2 {
      margin: 0;
      font-size: 24px;
      color: #333;
    }
    .meta {
      font-size: 14px;
      color: #777;
      margin: 10px 0 20px;
    }
    .content {
      font-size: 16px;
      line-height: 1.6;
      color: #444;
      white-space: pre-line; /* 줄바꿈 유지 */
      margin-bottom: 30px;
    }
    .actions {
      display: flex;
      gap: 10px;
    }
    .actions a,
    .actions button {
      padding: 8px 16px;
      border-radius: 6px;
      border: none;
      font-size: 14px;
      cursor: pointer;
      text-decoration: none;
    }
    .actions a.edit {
      background: #ffc107;
      color: #fff;
    }
    .actions button.delete {
      background: #dc3545;
      color: #fff;
    }
    .actions a.back {
      background: #007bff;
      color: #fff;
      margin-left: auto;
    }
    .actions a:hover,
    .actions button:hover {
      opacity: 0.9;
    }
  </style>
</head>
<body>
  <div class="detail-container">
    <h2>${board.title}</h2>
    <div class="meta">
      작성자: ${board.writer} | 작성일: ${board.createdAt}
    </div>
    <div class="content">
      ${board.content}
    </div>

    <div class="actions">
      <c:if test="${not empty sessionScope.loginUser 
                   and sessionScope.loginUser.username == board.writer}">
        <a href="/board/edit/${board.id}" class="edit">수정</a>
        <form action="/board/delete/${board.id}" method="post" style="display:inline"
              onsubmit="return confirm('삭제하시겠습니까?');">
          <button type="submit" class="delete">삭제</button>
        </form>
      </c:if>
      <a href="/board/list" class="back">목록으로</a>
    </div>
  </div>
</body>
</html>
