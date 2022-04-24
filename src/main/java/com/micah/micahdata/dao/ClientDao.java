package com.micah.micahdata.dao;

import com.micah.micahdata.po.ClientPo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ClientDao {

    @Insert("insert into client(client_id,client_name,client_email,client_password) " +
            "values(#{clientId},#{clientName},#{clientEmail},#{clientPassword})")
    public boolean insertClient(ClientPo clientPo);
}
