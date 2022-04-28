package com.micah.micahdata.controller;


import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.VisitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/visit")
public class VisitController {

    @Resource
    private VisitService visitService;

    @GetMapping("/new")
    public Response visit(@RequestParam("siteId") String siteId, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        String remoteHost = request.getRemoteHost();
        boolean bool = visitService.saveVisit(siteId, requestURI, remoteHost);
        if (bool) {
            return ResponseBuilder.success(true);
        } else {
            return ResponseBuilder.fail("visit fail");
        }
    }
}
