package com.micah.micahdata.util;

import cn.hutool.core.util.StrUtil;
import com.micah.micahdata.constant.Charsets;
import com.micah.micahdata.constant.Consts;

import java.util.Random;

/**
 * 字符串处理工具类<br>
 * 扩展了hutool的StrUtil
 *
 * @author tanghuang 2020年02月18日
 */
public class StringUtil extends StrUtil {

    /**
     * 字符串拼接
     *
     * @param args
     * @return
     */
    public static String concat(final Object... args) {
        StringBuilder str = new StringBuilder();
        for (Object arg : args) {
            str.append(String.valueOf(arg));
        }
        return str.toString();
    }

    /**
     * urlencode
     *
     * @param str
     * @param coding
     * @return
     */
    public static String encode(final String str, final String coding) {
        if (isEmpty(str)) {
            return Consts.EMPTY;
        }
        try {
            return java.net.URLEncoder.encode(str, coding);
        } catch (Exception e) {
            return str;
        }
    }

    /**
     * utf8 urlencode
     *
     * @param str
     * @return
     */
    public static String encode(final String str) {
        return encode(str, Charsets.UTF_8);
    }

    /**
     * urldecode
     *
     * @param str
     * @param coding
     * @return
     */
    public static String decode(final String str, final String coding) {
        if (isEmpty(str)) {
            return Consts.EMPTY;
        }
        try {
            return java.net.URLDecoder.decode(str, coding);
        } catch (Exception e) {
            return str;
        }
    }

    /**
     * utf8 urldecode
     *
     * @param str
     * @return
     */
    public static String decode(final String str) {
        return decode(str, Charsets.UTF_8);
    }


    /**
     * 从http://xxx.xxx:port/xxx?x=x
     * 中分离出URL部分
     * @param url
     * @return
     */
    public static String divideURL(final String url) {
        if (url == null) {
            return null;
        }
        int len = url.length();
        int i = 0;
        int begin = 0;
        int end = len;
        for (; i < len; i++) {
            if (i < len - 1 && url.charAt(i) == '/' && url.charAt(i + 1) == '/') {
                for (i = i + 2; i < len; i++) {
                    if (url.charAt(i) == '/') {
                        begin = i;
                        break;
                    }
                }
            }
            if (url.charAt(i) == '?') {
                end = i;
                break;
            }
        }
        return url.substring(begin, end);
    }

}
