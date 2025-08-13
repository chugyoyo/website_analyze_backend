package com.micah.micahdata.service;

import com.micah.micahdata.dao.VisitDao;
import com.micah.micahdata.dto.PageDto;
import com.micah.micahdata.dto.PageItem;
import com.micah.micahdata.dto.PvUvDto;
import com.micah.micahdata.po.PagePo;
import com.micah.micahdata.po.PvUvMonthPo;
import com.micah.micahdata.po.PvUvPo;
import com.micah.micahdata.po.VisitPo;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.util.TimeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.sql.Date;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

@Service
public class VisitService {

    @Resource
    private VisitDao visitDao;

    public boolean saveVisit(String visitSiteId, String url, String host) {
        VisitPo visitPo = new VisitPo(visitSiteId, new Date(System.currentTimeMillis()), url, host);
        return visitDao.insertVisit(visitPo);
    }

    public List<PageItem> getPageList(PageDto pageDto) {
        PagePo pagePo = new PagePo();
        pagePo.setOffset((pageDto.getPage() - 1) * pageDto.getLimit());
        pagePo.setSiteId(pageDto.getSiteId());
        if (pageDto.getUrl() == null) {
            pagePo.setUrlLike("");
        } else {
            pagePo.setUrlLike(pageDto.getUrl());
        }
        pagePo.setLimit(pageDto.getLimit());
        System.out.println(pagePo);
        return visitDao.getPageList(pagePo);
    }

    public PvUvDto getWeekData(String siteId) {
        // 当天0点
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        long now = c.getTimeInMillis();
        // 星期几
        int weekDay = c.get(Calendar.DAY_OF_WEEK) - 1;
        long start = now - 86400000L * weekDay;
        long end = now + 86400000L * (6 - weekDay);
        List<PvUvPo> list = visitDao.getRangeDailyPvUv(
                siteId,
                new java.util.Date(start),
                new java.util.Date(end));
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
                pvUvDto.addPvUv(pvUvPo.getPv(), pvUvPo.getUv());
                index++;
            } else {
                pvUvDto.addPvUv(0, 0);
            }
            tmpTime += 86400000L;
        }
        while (pvUvDto.getPv().size() < 7) {
            pvUvDto.addPvUv(0, 0);
        }
        return pvUvDto;
    }

    public PvUvDto getYearData(String siteId) {
        java.util.Date start = TimeUtil.getCurrYearFirst();
        java.util.Date end = TimeUtil.getCurrYearLast();
        List<PvUvPo> list = visitDao.getRangeDailyPvUv(siteId, start, end);
        PvUvDto pvUvDto = new PvUvDto();
        long tmpTime = start.getTime();
        int index = 0;
        PvUvPo pvUvPo;
        long diff;
        while (index < list.size() && tmpTime <= end.getTime()) {
            pvUvPo = list.get(index);
            diff = pvUvPo.getVisitTime().getTime() - tmpTime;
            // 0:00 ~ 23:59
            if (diff >= 0L && diff < 86400000L) {
                pvUvDto.addPvUv(pvUvPo.getPv(), pvUvPo.getUv());
                index++;
            } else {
                pvUvDto.addPvUv(0, 0);
            }
            tmpTime += 86400000L;
        }
        while (pvUvDto.getPv().size() < 366) {
            pvUvDto.addPvUv(0, 0);
        }
        return pvUvDto;
    }

    public PvUvDto getMonthData(String siteId) {
        java.util.Date start = TimeUtil.getCurrYearFirst();
        java.util.Date end = TimeUtil.getCurrYearLast();
        List<PvUvMonthPo> list = visitDao.getMonthPvUv(siteId, start, end);
        System.out.println(Arrays.toString(list.toArray()));
        System.out.println("start:" + start);
        System.out.println("end:" + end);
        PvUvDto result = new PvUvDto();
        int listIndex = 0;
        int monthIndex = 1;
        PvUvMonthPo po;
        while (monthIndex < 13 && listIndex < list.size()) {
            po = list.get(listIndex);
            if (po.getMonthTime() == monthIndex) {
                result.addPvUv(po.getPv(), po.getUv());
                listIndex++;
            } else {
                result.addPvUv(0, 0);
            }
            monthIndex++;
        }
        System.out.println(result);
        return result;
    }
}
