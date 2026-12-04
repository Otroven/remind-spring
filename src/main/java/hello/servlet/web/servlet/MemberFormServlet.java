package hello.servlet.web.servlet;

import hello.servlet.domain.member.MemberRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "memberFormServlet", urlPatterns = "/servlet/members/new-form")
public class MemberFormServlet extends HttpServlet {
    private MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        resp.setCharacterEncoding("utf-8");

        PrintWriter writer = resp.getWriter();
        writer.println("<!DOCTYPE html>");
        writer.println("<html lang=\"ko\">");
        writer.println("<head>");
        writer.println("  <meta charset=\"UTF-8\" />");
        writer.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />");
        writer.println("  <title>사용자 정보 입력</title>");
        writer.println("</head>");
        writer.println("<body>");
        writer.println("  <form action=\"/servlet/members/save\" method=\"post\">");
        writer.println("    <div>");
        writer.println("      <label for=\"username\">username:</label>");
        writer.println("      <input type=\"text\" id=\"username\" name=\"username\" required />");
        writer.println("    </div>");
        writer.println("    <div>");
        writer.println("      <label for=\"age\">age:</label>");
        writer.println("      <input type=\"text\" id=\"age\" name=\"age\" required />");
        writer.println("    </div>");
        writer.println("    <button type=\"submit\">submit</button>");
        writer.println("  </form>");
        writer.println("</body>");
        writer.println("</html>");




    }
}
