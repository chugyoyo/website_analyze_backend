package com.micah.micahdata.service;

import com.micah.micahdata.config.AppConfig;
import com.micah.micahdata.dao.ClientDao;
import com.micah.micahdata.dto.ClientDto;
import com.micah.micahdata.dto.ClientInfoDto;
import com.micah.micahdata.po.ClientPo;
import com.micah.micahdata.util.JWTUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class ClientService {
    @Resource
    private ClientDao clientDao;
    @Resource
    private AppConfig appConfig;

    public boolean createClient(ClientDto clientDto) {
        ClientPo clientPo = new ClientPo();
        clientPo.setClientId(clientDto.getClientId());
        clientPo.setClientName(clientDto.getClientName());
        clientPo.setClientEmail(clientDto.getClientEmail());
        clientPo.setClientPassword(clientDto.getClientPassword());
//        System.out.println(clientPo);
        return clientDao.insertClient(clientPo);
    }

    public ClientDto getClientByIdAndPwd(ClientDto clientDto) {
//        System.out.println(clientDto);
        ClientDto result = new ClientDto();
        ClientPo clientPo = new ClientPo();
        clientPo.setClientId(clientDto.getClientId());
        clientPo.setClientPassword(clientDto.getClientPassword());
//        System.out.println(clientPo);
        ClientPo sqlRes = clientDao.selectByIdAndPassword(clientPo);
        if (sqlRes == null) {
            return null;
        }
        result.setClientId(sqlRes.getClientId());
        result.setClientName(sqlRes.getClientName());
        return result;
    }

    /**
     * 生成token
     *
     * @param clientId
     * @return
     */
    public Map genJWT(String clientId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("clientId", clientId);
        System.out.println("token save clientId :" + clientId);
        String token = JWTUtil.createJWT(claims, appConfig.getJwtSubject(), appConfig.getJwtSecret(), appConfig.getJwtLife());
        HashMap<String, String> tokenMap = new HashMap<>();
        tokenMap.put("token", token);
        return tokenMap;
    }

    public ClientInfoDto clientInfo(String clientId) {
        ClientPo clientPo = new ClientPo();
        clientPo.setClientId(clientId);
        ClientPo clientPo2 = clientDao.selectById(clientPo);
        ClientInfoDto clientInfoDto = new ClientInfoDto();
        clientInfoDto.setName(clientPo2.getClientName());
        // 模拟数据（包装）,人人都是一样的介绍、头像，都是管理员。
        // 这是为了适配前端模板做出的牺牲
        clientInfoDto.setIntroduction("happy every day~");
        clientInfoDto.setAvatar("https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
        clientInfoDto.setRoles(new String[]{"admin"});
        return clientInfoDto;
    }
}
