<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>게시글 상세보기</title>
    <style>
        .container {
            width: 70%;
            margin: 30px auto;
            border: 1px solid #ccc;
            padding: 20px;
        }
        .title {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 15px;
        }
        .author, .date {
            color: #888;
            margin-bottom: 10px;
        }
        .content {
            white-space: pre-wrap;
            line-height: 1.5em;
            border-top: 1px solid #eee;
            padding-top: 15px;
        }
        button {
            margin-top: 20px;
            padding: 8px 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="title">${post.title}</div>
        <div class="content">${post.content}</div>

        <button onclick="location.href='/list'">게시글 목록으로</button>
    </div>
</body>
</html>
