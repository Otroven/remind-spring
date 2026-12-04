<%--
  Created by IntelliJ IDEA.
  User: leo_cho
  Date: 12/4/26
  Time: 10:16 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="hello.servlet.domain.member.Member" %>
<%@ page import="hello.servlet.domain.member.MemberRepository" %>

<%
    MemberRepository memberRepository = MemberRepository.getInstance();
    String username = request.getParameter("username");
    int age = Integer.parseInt(request.getParameter("age"));

    Member member = new Member(username, age);
    memberRepository.save(member);
%>

<html>
  <head>
    <title>Title</title>
  </head>
  <body>
  성공
  <ul>
    <li>id=<%=member.getId()%></li>
    <li>id=<%=member.getUserName()%></li>
    <li>id=<%=member.getAge()%></li>
  </ul>
  <a href="/index.html">메인</a>
  </body>
</html>
