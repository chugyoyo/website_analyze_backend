package com.micah.micahdata.web;

import cn.hutool.json.JSONUtil;
import com.micah.micahdata.config.AppConfig;
import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import com.micah.micahdata.util.JWTUtil;
import com.micah.micahdata.util.StringUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * 管理后台业务相关拦截器
 *
 * @author tanghuang 2020年02月25日
 */
@Slf4j
public class WebServiceInterceptor implements HandlerInterceptor {
    private static final String JSON_CONTENT_TYPE = "application/json;charset=UTF-8";


    @Autowired
    private AppConfig appConfig;

    /**
     * 在请求处理之前进行调用（Controller方法调用之前）
     *
     * @param request
     * @param response
     * @param handler
     * @return true，如果false，停止流程，api被拦截
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws
            Exception {
        log.info("request=>{}", request.getRemoteAddr() + request.getRequestURI());
        // 填充公共参数
        String token = request.getHeader("X-Token");
        WebContext.PublicParameter publicParameter = WebContext.getPublicParameter();
        publicParameter.setToken(token);

        if (StringUtil.isEmpty(token)) {
            setResponse(response, ResponseBuilder.tokenError());
            return false;
        }

        // 这里如果可解密，不报错，则说明token是正确的
        Claims claims = JWTUtil.parseJWT(appConfig.getJwtSecret(), token);

        // 验证过期否
        if (JWTUtil.isExpired(claims, appConfig.getJwtSubject())) {
            log.info("token过期，登录失败");
            setResponse(response, ResponseBuilder.tokenError());
            return false;
        }

        String clientId = String.valueOf(claims.get("clientId"));
        log.info("WebContext save:clientId=" + clientId);
        publicParameter.setClientId(clientId);
        // 检查token
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            // TODO
        }

        return true;
    }

    private void setResponse(ServletResponse response, Response result) {
        try {
            OutputStream os = response.getOutputStream();
            String jsonStr = JSONUtil.toJsonStr(result);
            os.write(jsonStr.getBytes(StandardCharsets.UTF_8));
            response.setContentType(JSON_CONTENT_TYPE);
        } catch (Exception ex) {
            log.warn("exception=" + ex);
        }
    }
}
