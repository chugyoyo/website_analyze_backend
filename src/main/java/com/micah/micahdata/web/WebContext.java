package com.micah.micahdata.web;

import lombok.Data;

/**
 * 存放用户web的上下文信息，主要是API接口的公共参数
 *
 * @author 吴泽欣
 */
public class WebContext {

    private static final ThreadLocal<PublicParameter> publicParameterHolder = new
            ThreadLocal<PublicParameter>() {
                @Override
                protected PublicParameter initialValue() {
                    return new PublicParameter();
                }
            };

    /**
     * 获得公共参数
     */
    public static PublicParameter getPublicParameter() {
        return publicParameterHolder.get();
    }

    /**
     * 清除
     */
    public static void clear() {
        publicParameterHolder.remove();
    }

    /**
     * token
     */
    public static String getToken() {
        PublicParameter p = publicParameterHolder.get();
        return p.getToken();
    }

    public static String getClientId() {
        PublicParameter p = publicParameterHolder.get();
        return p.getClientId();
    }

    /**
     * 公共参数列表
     */
    @Data
    public static class PublicParameter {

        /**
         * 访问token, 系统颁发，登录后必须传入，所有用户信息将只能通过token换取
         */
        private String token;

        /**
         * 用户id
         */
        private String clientId;
    }
}
