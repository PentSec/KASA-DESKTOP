package com.tplink.iot.model.home;

/* JADX INFO: loaded from: classes4.dex */
public class HomeCacheBean {
    private String deviceIdMD5;
    private long firstDiscoverTime;
    private boolean isDrag;
    private boolean isFavorite = true;
    private boolean isNewDevice;
    private int sortValue;

    public void cloneHomeCacheBean(HomeCacheBean homeCacheBean) {
        setFavorite(homeCacheBean.isFavorite);
        setDeviceIdMD5(homeCacheBean.getDeviceIdMD5());
        setSortValue(homeCacheBean.getSortValue());
        setFirstDiscoverTime(homeCacheBean.getFirstDiscoverTime());
        setNewDevice(homeCacheBean.isNewDevice);
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public long getFirstDiscoverTime() {
        return this.firstDiscoverTime;
    }

    public int getSortValue() {
        return this.sortValue;
    }

    public boolean isDrag() {
        return this.isDrag;
    }

    public boolean isFavorite() {
        return this.isFavorite;
    }

    public boolean isNewDevice() {
        return this.isNewDevice;
    }

    public void setDeviceIdMD5(String str) {
        this.deviceIdMD5 = str;
    }

    public void setDragFlag(boolean z11) {
        this.isDrag = z11;
    }

    public void setFavorite(boolean z11) {
        this.isFavorite = z11;
    }

    public void setFirstDiscoverTime(long j11) {
        this.firstDiscoverTime = j11;
    }

    public void setNewDevice(boolean z11) {
        this.isNewDevice = z11;
    }

    public void setSortValue(int i11) {
        this.sortValue = i11;
    }

    public String toString() {
        return "HomeCacheBean{isFavorite=" + this.isFavorite + ", isNewDevice=" + this.isNewDevice + ", firstDiscoverTime=" + this.firstDiscoverTime + ", sortValue=" + this.sortValue + ", deviceIdMD5='" + this.deviceIdMD5 + "'}";
    }
}
