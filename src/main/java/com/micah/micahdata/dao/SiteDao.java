package com.micah.micahdata.dao;

import com.micah.micahdata.dto.SiteDto;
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

    @Select("select site_id,site_name,site_pv,site_uv from site where site_client_id = #{clientId}")
    public List<SiteDto> getSitesByClientId(String clientId);
}
