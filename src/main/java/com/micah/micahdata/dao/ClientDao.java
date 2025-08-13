package com.micah.micahdata.dao;

import com.micah.micahdata.po.ClientPo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ClientDao {

    @Insert("insert into client(client_id,client_name,client_email,client_password) " +
            "values(#{clientId},#{clientName},#{clientEmail},#{clientPassword})")
    public boolean insertClient(ClientPo clientPo);

    @Select("select * from client where " +
            "client_id = #{clientId} " +
            "and client_password = #{clientPassword}")
    public ClientPo selectByIdAndPassword(ClientPo clientPo);

    @Select("select * from client where " +
            "client_id = #{clientId} ")
    public ClientPo selectById(ClientPo clientPo);
}
