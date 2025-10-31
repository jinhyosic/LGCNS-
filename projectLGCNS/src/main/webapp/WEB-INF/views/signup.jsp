<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>회원가입</title>
</head>
<body>
    <h2>회원가입</h2>
    <form action="/signup" method="post" accept-charset="UTF-8">
        <label for="username">아이디:</label>
        <input type="text" id="id" name="id" required><br><br>

        <label for="password">비밀번호:</label>
        <input type="password" id="pw" name="pw" required><br><br>


        <button type="submit">가입하기</button>
    </form>
</body>
</html>
