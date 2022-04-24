package com.micah.micahdata.dao;

import com.micah.micahdata.po.VisitPo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface VisitDao {

    @Insert("insert into visit(visit_site_id,visit_time,visit_url,visit_host) " +
            "values(#{visitSiteId},#{visitTime},#{visitUrl},#{visitHost})")
    public boolean insertVisit(VisitPo visitPo);
}
