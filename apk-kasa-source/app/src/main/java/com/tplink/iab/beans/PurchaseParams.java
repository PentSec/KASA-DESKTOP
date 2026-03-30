package com.tplink.iab.beans;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PurchaseParams {
    private String currency;
    private List<DeviceParams> deviceList;
    private String productGroup;
    private String productId;
    private int productType;

    public static class DeviceParams {
        String deviceId;
        String deviceType;

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getDeviceType() {
            return this.deviceType;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setDeviceType(String str) {
            this.deviceType = str;
        }
    }

    public String getCurrency() {
        return this.currency;
    }

    public List<DeviceParams> getDeviceList() {
        return this.deviceList;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getProductType() {
        return this.productType;
    }

    public void setCurrency(String str) {
        this.currency = str;
    }

    public void setDeviceList(List<DeviceParams> list) {
        this.deviceList = list;
    }

    public void setProductGroup(String str) {
        this.productGroup = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setProductType(int i11) {
        this.productType = i11;
    }
}
