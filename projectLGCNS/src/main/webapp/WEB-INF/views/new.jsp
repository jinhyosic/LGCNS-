<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>게시글 작성</title>
    <style>
        form { width: 60%; margin: 30px auto; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input[type="text"], textarea {
            width: 100%; padding: 8px; margin-top: 5px; box-sizing: border-box;
        }
        textarea { height: 150px; }
        button { margin-top: 15px; padding: 10px 15px; }
    </style>
</head>
<body>
    <h2 align="center">게시글 작성</h2>
    <form action="/post/create" method="post">
        <label for="title">제목</label>
        <input type="text" id="title" name="title" required />

        <label for="content">내용</label>
        <textarea id="content" name="content" required></textarea>

        <button type="submit">글 작성 완료</button>
    </form>
</body>
</html>
