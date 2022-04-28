package com.micah.micahdata.web;

import com.micah.micahdata.resp.Response;
import com.micah.micahdata.resp.ResponseBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.sql.SQLException;

/**
 * 统一的RestController异常拦截处理
 *
 * @author 吴泽欣
 */
@Slf4j
@RestControllerAdvice
public class WebAppExceptionAdvice {

    /**
     * 默认异常处理
     * @param ex
     * @return
     */
    @ExceptionHandler({Exception.class})
    @ResponseBody
    public Response exceptionHandler(Exception ex) {
        log.error("ExceptionMsg:{}, Exception:{}", ex.getMessage(), ex);
        return ResponseBuilder.exception("system exception");
    }

    /**
     * SQL异常
     */
    @ExceptionHandler(SQLException.class)
    @ResponseBody
    public Response handleSqlException(SQLException ex) {
        log.error("SQLException:{}", ex.getMessage());
        return ResponseBuilder.exception("sql exception");
    }
}
