package com.micah.micahdata.po;

import java.sql.Date;

/**
 * 数据库网站一次访问的抽象对象
 */
public class VisitPo {
    private String visitSiteId;
    private Date visitTime;
    private String visitUrl;
    private String visitHost;

    public VisitPo(String visitSiteId, Date visitTime, String visitUrl, String visitHost) {
        this.visitSiteId = visitSiteId;
        this.visitTime = visitTime;
        this.visitUrl = visitUrl;
        this.visitHost = visitHost;
    }

    public VisitPo() {
    }

    public String getVisitSiteId() {
        return visitSiteId;
    }

    public void setVisitSiteId(String visitSiteId) {
        this.visitSiteId = visitSiteId;
    }

    public Date getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(Date visitTime) {
        this.visitTime = visitTime;
    }

    public String getVisitUrl() {
        return visitUrl;
    }

    public void setVisitUrl(String visitUrl) {
        this.visitUrl = visitUrl;
    }

    public String getVisitHost() {
        return visitHost;
    }

    public void setVisitHost(String visitHost) {
        this.visitHost = visitHost;
    }

    @Override
    public String toString() {
        return "VisitPo{" +
                "visitSiteId='" + visitSiteId + '\'' +
                ", visitTime=" + visitTime +
                ", visitUrl='" + visitUrl + '\'' +
                ", visitHost='" + visitHost + '\'' +
                '}';
    }
}
