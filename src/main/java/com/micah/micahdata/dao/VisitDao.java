package com.micah.micahdata.dao;

import com.micah.micahdata.dto.PageItem;
import com.micah.micahdata.po.PagePo;
import com.micah.micahdata.po.PvUvMonthPo;
import com.micah.micahdata.po.PvUvPo;
import com.micah.micahdata.po.VisitPo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Date;
import java.util.List;

@Mapper
public interface VisitDao {

    @Insert("insert into visit(visit_site_id,visit_time,visit_url,visit_host) " +
            "values(#{visitSiteId},#{visitTime},#{visitUrl},#{visitHost})")
    public boolean insertVisit(VisitPo visitPo);


    @Select("select visit_url url,count(visit_url) pv,count(distinct visit_host,visit_time) uv " +
            "from visit " +
            "where visit_site_id = #{siteId} " +
            "and visit_url like concat('%',#{urlLike},'%') " +
            "group by visit_url " +
            "limit #{offset},#{limit}")
    public List<PageItem> getPageList(PagePo pagePo);

    @Select("select month_time,count(distinct visit_host,visit_time) uv,count(visit_site_id) pv\n" +
            "from site left join visit_month\n" +
            "on site_id = visit_site_id\n" +
            "where site_id = #{siteId}\n" +
            "and visit_time between #{start} and #{end}\n" +
            "group by year_time,month_time")
    public List<PvUvMonthPo> getMonthPvUv(String siteId, Date start, Date end);

    @Select("select visit_time,count(distinct visit_host,visit_time) uv,count(visit_site_id) pv\n" +
            "from site left join visit\n" +
            "on site_id = visit_site_id\n" +
            "where site_id = #{siteId}\n" +
            "and visit_time between #{start} and #{end}\n" +
            "group by visit_time\n" +
            "order by visit_time\n")
    public List<PvUvPo> getRangeDailyPvUv(String siteId, Date start, Date end);

}
