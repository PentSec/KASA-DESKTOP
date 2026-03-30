package com.tplink.cloud.bean.firmware.result;

import java.util.ArrayList;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareListResult {

    @c(alternate = {"fwVersions"}, value = "fwList")
    private List<FirmwareInfoResult> fwList = new ArrayList();

    public List<FirmwareInfoResult> getFwList() {
        return this.fwList;
    }

    public void setFwList(List<FirmwareInfoResult> list) {
        this.fwList = list;
    }
}
