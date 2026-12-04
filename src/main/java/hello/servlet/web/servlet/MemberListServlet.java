package hello.servlet.web.servlet;
import hello.servlet.domain.member.Member;
import hello.servlet.domain.member.MemberRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "memberListServlet", urlPatterns = "/servlet/members")
public class MemberListServlet extends HttpServlet {
    private MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Member> members = memberRepository.findAll();

        resp.setContentType("text/html");
        resp.setCharacterEncoding("utf-8");

        StringBuilder rows = new StringBuilder();
        for (Member member : members) {
            rows.append("  <tr>\n")
                    .append("    <td>").append(member.getId()).append("</td>\n")
                    .append("    <td>").append(member.getUserName()).append("</td>\n")
                    .append("    <td>").append(member.getAge()).append("</td>\n")
                    .append("  </tr>\n");
        }

        PrintWriter writer = resp.getWriter();
        writer.write("<html>\n" +
                "<head>\n" +
                "  <meta charset=\"UTF-8\">\n" +
                "  <title>Members</title>\n" +
                "</head>\n" +
                "<body>\n" +
                "<a href=\"/index.html\">메인</a>\n" +
                "<table border=\"1\">\n" +
                "  <thead>\n" +
                "    <tr><th>id</th><th>username</th><th>age</th></tr>\n" +
                "  </thead>\n" +
                "  <tbody>\n" +
                rows.toString() +
                "  </tbody>\n" +
                "</table>\n" +
                "</body>\n" +
                "</html>");
    }
}
