package com.micah.micahdata.dto;

import lombok.Data;

@Data
public class PageDto {
    String url;
    int page;
    int limit;
    String sort;
}
