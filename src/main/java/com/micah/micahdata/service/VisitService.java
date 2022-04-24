package com.micah.micahdata.service;

import com.micah.micahdata.dao.VisitDao;
import com.micah.micahdata.po.VisitPo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.sql.Date;

@Service
public class VisitService {

    @Resource
    private VisitDao visitDao;

    public boolean saveVisit(String visitSiteId, String url, String host) {
        VisitPo visitPo = new VisitPo(visitSiteId, new Date(System.currentTimeMillis()), url, host);
        return visitDao.insertVisit(visitPo);
    }
}
