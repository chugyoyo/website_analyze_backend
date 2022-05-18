package com.micah.micahdata.controller;

import com.micah.micahdata.dto.SiteDto;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.SiteService;
import com.micah.micahdata.web.WebContext;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/site")
public class SiteController {

    @Resource
    private SiteService siteService;

    @PostMapping("/create")
    public Response createSite(@RequestBody SiteDto siteDto) {
        String clientId = WebContext.getClientId();
        boolean bool = siteService.createSite(clientId, siteDto.getSiteName());
        if (bool) {
            return ResponseBuilder.success(null);
        } else {
            return ResponseBuilder.fail("fail to create site");
        }
    }

    @GetMapping("/list")
    public Response siteList() {
        String clientId = WebContext.getClientId();
        List<SiteDto> siteList = siteService.getSiteList(clientId);
        return ResponseBuilder.success(siteList);
    }

    @GetMapping("/info")
    public Response siteInfo(@RequestParam("siteId") String siteId) {
        return ResponseBuilder.success(siteService.getSiteInfo(siteId));
    }
}
