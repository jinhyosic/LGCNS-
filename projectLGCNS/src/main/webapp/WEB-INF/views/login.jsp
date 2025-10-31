<!-- login.jsp -->
<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <meta charset="UTF-8" />
    <title>로그인 페이지</title>
</head>
<body>
    <h2>로그인</h2>
    <form action="/login" method="post">
        <label for="id">ID:</label>
        <input type="text" id="id" name="id" required /><br/><br/>
        <label for="pw">PW:</label>
        <input type="password" id="pw" name="pw" required /><br/><br/>
        <input type="submit" value="로그인" />

        <hr>
        <button onclick="location.href='/signup'">회원가입</button>
    </form>
</body>
</html>
