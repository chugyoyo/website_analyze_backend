package com.micah.micahdata.controller;

import com.micah.micahdata.dto.PageDto;
import com.micah.micahdata.dto.PageItem;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.VisitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/stats")
public class StatsController {

    @Resource
    private VisitService visitService;

    @GetMapping("/page/list")
    public Response pageList(PageDto pageDto) {
        List<PageItem> pageList = visitService.getPageList(pageDto);
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("items", pageList);
        hashMap.put("total", pageList.size());
        return ResponseBuilder.success(hashMap);
    }

    @GetMapping("/week")
    public Response week(@RequestParam("siteId") String siteId) {
        return ResponseBuilder.success(visitService.getWeekData(siteId));
    }

    @GetMapping("/year")
    public Response year(@RequestParam("siteId") String siteId){
        return ResponseBuilder.success(visitService.getYearData(siteId));
    }

    @GetMapping("/month")
    public Response month(@RequestParam("siteId") String siteId){
        return ResponseBuilder.success(visitService.getMonthData(siteId));
    }

}
