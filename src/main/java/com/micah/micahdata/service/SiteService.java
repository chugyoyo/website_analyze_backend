package com.micah.micahdata.service;

import cn.hutool.core.lang.UUID;
import com.micah.micahdata.dao.SiteDao;
import com.micah.micahdata.dto.SiteDto;
import com.micah.micahdata.dto.SiteInfoDto;
import com.micah.micahdata.po.SitePo;
import com.micah.micahdata.web.WebContext;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SiteService {

    @Resource
    private SiteDao siteDao;

    public boolean createSite(String clientId, String siteName) {
        if (siteDao.containsSiteName(siteName, clientId)) {
            return false;
        }
        SitePo sitePo = new SitePo();
        sitePo.setSiteName(siteName);
        sitePo.setSiteId(UUID.fastUUID().toString());
        sitePo.setSiteClientId(clientId);
        return siteDao.insertSite(sitePo);
    }

    public List<SiteDto> getSiteList(String clientId) {
        return siteDao.getSitesByClientId(clientId);
    }

    public SiteInfoDto getSiteInfo(String siteId) {
        return siteDao.getSiteInfo(siteId);
    }
}
