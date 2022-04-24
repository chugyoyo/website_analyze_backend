package com.micah.micahdata.controller;

import com.micah.micahdata.dto.ClientDto;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.ClientService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Resource
    private ClientService clientService;

    @PostMapping("/create")
    public Response createClient(@RequestBody ClientDto clientDto){
        System.out.println(clientDto);
        boolean bool = clientService.createClient(clientDto);
        if(bool){
            return ResponseBuilder.success(true);
        }else {
            return ResponseBuilder.fail(false);
        }
    }
}
