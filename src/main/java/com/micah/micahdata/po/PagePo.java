package com.micah.micahdata.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页查询的数据库模型
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagePo {
    String siteId;
    String urlLike;
    int offset;
    int limit;
}
