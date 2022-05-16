package com.micah.micahdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PageItem {
    String url;
    int pv;
    int uv;
}
