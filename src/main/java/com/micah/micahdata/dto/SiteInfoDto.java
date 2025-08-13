package com.micah.micahdata.dto;

import lombok.Data;

@Data
public class SiteInfoDto {
    private String siteName;
    private int ip;
    private int pv;
    private int uv;
}
