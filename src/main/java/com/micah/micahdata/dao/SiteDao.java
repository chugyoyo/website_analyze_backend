package com.micah.micahdata.dao;

import com.micah.micahdata.dto.SiteDto;
import com.micah.micahdata.dto.SiteInfoDto;
import com.micah.micahdata.po.SitePo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SiteDao {

    @Insert("insert into site(site_id,site_client_id,site_name) " +
            "values(#{siteId},#{siteClientId},#{siteName})")
    public boolean insertSite(SitePo sitePo);

    @Select("select site_id,site_name " +
            "from site " +
            "where site_client_id = #{clientId}")
    public List<SiteDto> getSitesByClientId(String clientId);

    /**
     * 用左连接查询
     * 某个siteId对应的siteName、ip等信息
     * @param siteId
     * @return
     */
    @Select("select site_name,count(distinct visit_host) ip,count(distinct visit_host,visit_time) uv,count(visit_site_id) pv " +
            "from site left join visit " +
            "on site_id = visit_site_id " +
            "where site_id = #{siteId} " +
            "group by visit_site_id")
    public SiteInfoDto getSiteInfo(String siteId);

    @Select("select count(*) from site " +
            "where site_name = #{siteName} " +
            "and site_client_id  = #{clientId}")
    public boolean containsSiteName(String siteName,String clientId);
}
