package com.tplink.cloud.bean.device.params;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceListPageParams extends DeviceListParams {
    private List<String> deviceTypeList;
    private int index;
    private int limit;

    public DeviceListPageParams() {
    }

    public List<String> getDeviceTypeList() {
        return this.deviceTypeList;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setDeviceTypeList(List<String> list) {
        this.deviceTypeList = list;
    }

    public void setIndex(int i11) {
        this.index = i11;
    }

    public void setLimit(int i11) {
        this.limit = i11;
    }

    public DeviceListPageParams(String str, String str2, int i11, int i12) {
        super(str, str2);
        this.index = i11;
        this.limit = i12;
    }

    public DeviceListPageParams(String str, int i11, int i12, List<String> list) {
        super(str, null);
        this.index = i11;
        this.limit = i12;
        this.deviceTypeList = list;
    }

    public DeviceListPageParams(String str, int i11, int i12, String... strArr) {
        super(str, null);
        this.index = i11;
        this.limit = i12;
        this.deviceTypeList = Arrays.asList(strArr);
    }
}
