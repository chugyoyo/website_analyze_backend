package com.micah.micahdata.dto;

import lombok.Data;

@Data
public class PageDto {
    String siteId;
    String url;
    int page;
    int limit;
}
