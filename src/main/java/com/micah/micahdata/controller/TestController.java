package com.micah.micahdata.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/ip")
    public String getIp(HttpServletRequest request) {
        return request.getRemoteHost();
    }

    @GetMapping("/port")
    public String getPort(HttpServletRequest request){
        return String.valueOf(request.getRemotePort());
    }

    @GetMapping("/record")
    public void record(HttpServletRequest request){
        String requestURI = request.getRequestURI();
        String userAgent = request.getHeader("User-Agent");
        int remotePort = request.getRemotePort();
        String remoteHost = request.getRemoteHost();

        // ——————————————————————————————————————————————————————————————————————————————————————————————————

        System.out.println(requestURI);
        System.out.println(userAgent);
        System.out.println(remotePort);
        System.out.println(remoteHost);
    }
}
