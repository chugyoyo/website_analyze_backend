package com.micah.micahdata.service;

import com.micah.micahdata.dao.ClientDao;
import com.micah.micahdata.dto.ClientDto;
import com.micah.micahdata.po.ClientPo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ClientService {
    @Resource
    private ClientDao clientDao;

    public boolean createClient(ClientDto clientDto){
        ClientPo clientPo = new ClientPo();
        clientPo.setClientId(clientDto.getClientId());
        clientPo.setClientName(clientDto.getClientName());
        clientPo.setClientEmail(clientDto.getClientEmail());
        clientPo.setClientPassword(clientDto.getClientPassword());
        System.out.println(clientPo);
        return clientDao.insertClient(clientPo);
    }
}
