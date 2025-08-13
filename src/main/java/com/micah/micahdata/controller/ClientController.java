package com.micah.micahdata.controller;

import com.micah.micahdata.config.AppConfig;
import com.micah.micahdata.dto.ClientDto;
import com.micah.micahdata.dto.ClientInfoDto;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.service.ClientService;
import com.micah.micahdata.util.JWTUtil;
import com.micah.micahdata.web.WebContext;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/client")
public class ClientController {

    @Resource
    private ClientService clientService;

    /**
     * 用户登录
     * 账号id+密码
     *
     * @param clientDto
     * @return
     */
    @PostMapping("/login")
    public Response login(@RequestBody ClientDto clientDto) {
        ClientDto client = clientService.getClientByIdAndPwd(clientDto);
        if (client == null) {
            return ResponseBuilder.fail("wrong id + pwd");
        } else {
            return ResponseBuilder.success(clientService.genJWT(client.getClientId()));
        }
    }

    /**
     * 新建用户
     *
     * @param clientDto
     * @return
     */
    @PostMapping("/create")
    public Response createClient(@RequestBody ClientDto clientDto) {
        boolean bool = clientService.createClient(clientDto);
        if (bool) {
            return ResponseBuilder.success(true);
        } else {
            return ResponseBuilder.fail("client exists");
        }
    }

    /**
     * 获取客户信息
     *
     * @return
     */
    @GetMapping("/info")
    public Response clientInfo() {
        String clientId = WebContext.getClientId();
        ClientInfoDto clientInfoDto = clientService.clientInfo(clientId);
        if (clientInfoDto == null) {
            return ResponseBuilder.fail("client not exists");
        } else {

            return ResponseBuilder.success(clientInfoDto);
        }
    }

    /**
     * 前端登录信息注销，只为了得到一个响应，就会reset所有的东西，
     * 这样前端会回到最初的状态。前端+后端也就回到了最初的状态
     *
     * @return
     */
    @PostMapping("/logout")
    public Response logout() {
        return ResponseBuilder.success(null);
    }
}
