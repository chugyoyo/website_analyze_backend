package com.micah.micahdata.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 应用配置
 *
 * @author tanghuang 2020年02月21日
 */
@Data
@Component
public class AppConfig {

    @Value("${jwt.subject}")
    private String jwtSubject;

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.life}")
    private long jwtLife;
}
