<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>게시글 리스트</title>
    <style>
        table { border-collapse: collapse; width: 80%; margin: 20px auto; }
        th, td { border: 1px solid #666; padding: 8px; text-align: center; }
        th { background-color: #eee; }
    </style>
</head>
<body>
    <h2 align="center">게시글 리스트</h2>
    <table>
        <thead>
            <tr>
                <th>번호</th>
                <th>제목</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="post" items="${posts}">
                <tr>
                    <td>${post.id}</td>
                    <td><a href="/post/${post.id}">${post.title}</a></td>

                </tr>
            </c:forEach>
            <c:if test="${empty posts}">
                <tr>
                    <td colspan="4">게시글이 없습니다.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
    <button onclick="location.href='/new'">글쓰기</button>
</body>
</html>
