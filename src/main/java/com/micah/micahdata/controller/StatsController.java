package com.micah.micahdata.controller;

import com.micah.micahdata.dto.PageDto;
import com.micah.micahdata.dto.PageItem;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/stats")
public class StatsController {

    @GetMapping("/page/list")
    public Response pageList(PageDto pageDto) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("items",new Object[]{
                new PageItem("/charts/mix-chart-year",30,2),
                new PageItem("/",185,19),
                new PageItem("/table/complex-table-page",20,1)
        });
        hashMap.put("total",3);
        return ResponseBuilder.success(hashMap);
    }
}
