package com.micah.micahdata.resp;

import com.micah.micahdata.resp.Response;

public class ResponseBuilder {

    public static Response success(Object obj) {
        return new Response(20000, "success response", obj);
    }

    public static Response exception(String msg) {
        return new Response(50001, msg, null);
    }

    public static Response tokenError() {
        return new Response(50014, "token error", null);
    }

    public static Response fail(String msg) {
        return new Response(50002, msg, null);
    }
}
