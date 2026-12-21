package hello.typeconverter.controller;

import hello.typeconverter.type.IpPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello-v1")
    public String helloV1(HttpServletRequest request) {
        String data = request.getParameter("data"); // query parameters all 'String' type
        int parsedInt = Integer.parseInt(data);
        System.out.println("parsedInt = " + parsedInt);
        return "OK";
    }

    @GetMapping("/hello-v2")
    public String helloV2(@RequestParam Integer data) {
        System.out.println("data = " + data);
        return "OK";
    }

    @GetMapping("/ip-port")
    public String ipPort(@RequestParam IpPort data) {
        System.out.println("ip = " + data.getIp());
        System.out.println("port = " + data.getPort());
        return "OK";
    }



}
