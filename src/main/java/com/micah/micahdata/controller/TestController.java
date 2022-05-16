package com.micah.micahdata.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/ip")
    public String getIp(HttpServletRequest request) {
        return request.getRemoteHost();
    }

    @GetMapping("/port")
    public String getPort(HttpServletRequest request) {
        return String.valueOf(request.getRemotePort());
    }

    @GetMapping("/record")
    public void record(@RequestParam String url,HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        String userAgent = request.getHeader("User-Agent");
        String refer = request.getHeader("referer");
        System.out.println(request.getHeaderNames());
        int remotePort = request.getRemotePort();
        String remoteHost = request.getRemoteHost();
        Date date = new Date();
        long currentTimeMillis = System.currentTimeMillis();

        // ——————————————————————————————————————————————————————————————————————————————————————————————————

        System.out.println("url" + url);
        System.out.println("refer" + refer);
        System.out.println(requestURI);
        System.out.println(userAgent);
        System.out.println(remotePort);
        System.out.println(remoteHost);
        System.out.println(date);
        System.out.println(currentTimeMillis);

    }
}
