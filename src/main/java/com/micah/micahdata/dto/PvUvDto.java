package com.micah.micahdata.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class PvUvDto {
    private List<Integer> pv;
    private List<Integer> uv;

    public PvUvDto() {
        pv = new ArrayList<>();
        uv = new ArrayList<>();
    }

    public void addPvUv(int pv, int uv) {
        this.pv.add(pv);
        this.uv.add(uv);
    }
}
