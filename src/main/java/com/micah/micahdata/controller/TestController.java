package com.micah.micahdata.controller;

import cn.hutool.core.lang.UUID;
import com.micah.micahdata.dao.SiteDao;
import com.micah.micahdata.dao.VisitDao;
import com.micah.micahdata.dto.PvUvDto;
import com.micah.micahdata.po.PvUvPo;
import com.micah.micahdata.po.SitePo;
import com.micah.micahdata.po.VisitPo;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.SiteService;
import com.micah.micahdata.service.VisitService;
import com.micah.micahdata.util.StringUtil;
import com.micah.micahdata.util.TestUtil;
import com.micah.micahdata.util.TimeUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    @Resource
    private SiteDao siteDao;

    @Resource
    private VisitDao visitDao;

    @Resource
    private VisitService visitService;

    @GetMapping("/ip")
    public String getIp(HttpServletRequest request) {
        return request.getRemoteHost();
    }

    @GetMapping("/port")
    public String getPort(HttpServletRequest request) {
        return String.valueOf(request.getRemotePort());
    }

    @GetMapping("/record")
    public void record(@RequestParam String url, HttpServletRequest request) {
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

    @GetMapping("/genSiteData")
    public void genSiteData() throws ParseException {
        String siteId = UUID.fastUUID().toString();
        SitePo sitePo = new SitePo();
        sitePo.setSiteId(siteId);
        sitePo.setSiteName(TestUtil.getRandomString(10));
        sitePo.setSiteClientId("admin");
        siteDao.insertSite(sitePo);

        VisitPo visitPo = new VisitPo();
        String[] urls = new String[]{
                "/table/complex-table-page",
                "/charts/mix-chart-week",
                "/charts/mix-chart-year-month",
                "/charts/mix-chart-year",
                "/dashboard"
        };
        String[] hosts = new String[]{
                TestUtil.randomHost(),
                TestUtil.randomHost(),
                TestUtil.randomHost(),
                TestUtil.randomHost(),
                TestUtil.randomHost(),
                TestUtil.randomHost(),
                TestUtil.randomHost()
        };
        for (int i = 0; i < 10000; i++) {
            visitPo.setVisitUrl(urls[(int) (urls.length * Math.random())]);
            visitPo.setVisitTime(new java.sql.Date(TestUtil.getRandomDate()));
            visitPo.setVisitSiteId(siteId);
            visitPo.setVisitHost(hosts[(int) (hosts.length * Math.random())]);
            visitDao.insertVisit(visitPo);
        }
    }

    @GetMapping("/visit/week")
    public Response weekStats() {
        // 当天0点
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        long now = c.getTimeInMillis();
        // 星期几
        int weekDay = c.get(Calendar.DAY_OF_WEEK) - 1;
        System.out.println("weekDay" + weekDay);
        long start = now - 86400000L * weekDay;
        long end = now + 86400000L * (6 - weekDay);
        System.out.println("start" + new Date(start));
        System.out.println("end" + new Date(end));
        List<PvUvPo> list = visitDao.getRangeDailyPvUv(
                "2049641b-a8d6-4ead-9693-7b7d61dad361",
                new Date(start),
                new Date(end));
        System.out.println(Arrays.toString(list.toArray()));
        PvUvDto pvUvDto = new PvUvDto();
        long tmpTime = start;
        int index = 0;
        PvUvPo pvUvPo;
        long diff;
        while (index < list.size() && tmpTime <= end) {
            pvUvPo = list.get(index);
            diff = pvUvPo.getVisitTime().getTime() - tmpTime;
            // 0:00 ~ 23:59
            if (diff >= 0L && diff < 86400000L) {
                System.out.println("pv 0+:" + new Date(tmpTime));
                pvUvDto.addPvUv(pvUvPo.getPv(), pvUvPo.getUv());
                index++;
            } else {
                System.out.println("pv 0:" + new Date(tmpTime));
                pvUvDto.addPvUv(0, 0);
            }
            tmpTime += 86400000L;
        }
        while (pvUvDto.getPv().size() < 7) {
            pvUvDto.addPvUv(0, 0);
        }
        return ResponseBuilder.success(pvUvDto);
    }

    @GetMapping("/visit/year")
    public Response yearStats() {
        long now = System.currentTimeMillis();
        List<PvUvPo> list = visitDao.getRangeDailyPvUv("2049641b-a8d6-4ead-9693-7b7d61dad361",
                TimeUtil.getCurrYearFirst(),
                TimeUtil.getCurrYearLast());
        System.out.println(TimeUtil.getCurrYearFirst());
        System.out.println(TimeUtil.getCurrYearLast());
        PvUvDto pvUvDto = new PvUvDto();
        for (PvUvPo pvUvPo : list) {
            pvUvDto.addPvUv(pvUvPo.getPv(), pvUvPo.getUv());
        }
        while (pvUvDto.getPv().size() < 366) {
            pvUvDto.addPvUv(0, 0);
        }
        return ResponseBuilder.success(pvUvDto);
    }

    @GetMapping("/month")
    public Response month(@RequestParam("siteId") String siteId){
        return ResponseBuilder.success(visitService.getMonthData(siteId));
    }

}
