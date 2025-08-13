package com.micah.micahdata.po;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class PvUvPo {
    private int pv;
    private int uv;
    private Date visitTime;
}
