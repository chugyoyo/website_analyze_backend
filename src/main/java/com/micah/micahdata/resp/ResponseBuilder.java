package com.micah.micahdata.resp;

import com.micah.micahdata.resp.Response;

public class ResponseBuilder {

    public static Response success(Object obj){
        return new Response(100,"success response",obj);
    }

    public static Response fail(Object obj){
        return new Response(200,"fail response",obj);
    }
}
