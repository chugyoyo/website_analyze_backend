package com.micah.micahdata.dto;

import lombok.Data;

@Data
public class ClientInfoDto {
    private String name;
    private String avatar;
    private String[] roles;
    private String introduction;
}
