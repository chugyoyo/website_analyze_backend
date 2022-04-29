package com.micah.micahdata.po;

import lombok.Data;

@Data
public class SitePo {
    private String siteId;
    private String siteClientId;
    private String siteName;
    private int sitePv;
    private int siteUv;
}
