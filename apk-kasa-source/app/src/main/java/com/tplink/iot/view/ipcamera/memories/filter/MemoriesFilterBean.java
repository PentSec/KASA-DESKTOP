package com.tplink.iot.view.ipcamera.memories.filter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesFilterBean implements Serializable {
    private String designatedDeviceidMD5;
    private boolean hasCloudVideo;
    private boolean hasPicture;
    private boolean hasSummaryVideo;
    private boolean hasVideo;
    private List<String> onlyDeviceName = new ArrayList();
    private boolean onlyLike;
    private boolean onlyUnLick;

    public String getDesignatedDeviceidMD5() {
        return this.designatedDeviceidMD5;
    }

    public List<String> getOnlyDeviceName() {
        return this.onlyDeviceName;
    }

    public boolean isHasCloudVideo() {
        return this.hasCloudVideo;
    }

    public boolean isHasPicture() {
        return this.hasPicture;
    }

    public boolean isHasSummaryVideo() {
        return this.hasSummaryVideo;
    }

    public boolean isHasVideo() {
        return this.hasVideo;
    }

    public boolean isOnlyLike() {
        return this.onlyLike;
    }

    public boolean isOnlyUnLick() {
        return this.onlyUnLick;
    }

    public boolean isSelectAll() {
        boolean z11;
        List<String> list;
        boolean z12 = this.hasVideo;
        return (!(z12 || this.hasCloudVideo || this.hasPicture || this.hasSummaryVideo) || (z12 && this.hasCloudVideo && this.hasPicture && this.hasSummaryVideo)) && (!((z11 = this.onlyLike) || this.onlyUnLick) || (z11 && this.onlyUnLick)) && (((list = this.onlyDeviceName) == null || list.size() <= 0) && this.designatedDeviceidMD5 == null);
    }

    public void selectAll() {
        this.hasVideo = false;
        this.hasCloudVideo = false;
        this.hasSummaryVideo = false;
        this.hasPicture = false;
        this.onlyLike = false;
        this.onlyUnLick = false;
        this.onlyDeviceName = new ArrayList(0);
        this.designatedDeviceidMD5 = null;
    }

    public void setDesignatedDeviceidMD5(String str) {
        this.designatedDeviceidMD5 = str;
    }

    public void setHasCloudVideo(boolean z11) {
        this.hasCloudVideo = z11;
    }

    public void setHasPicture(boolean z11) {
        this.hasPicture = z11;
    }

    public void setHasSummaryVideo(boolean z11) {
        this.hasSummaryVideo = z11;
    }

    public void setHasVideo(boolean z11) {
        this.hasVideo = z11;
    }

    public void setOnlyDeviceName(List<String> list) {
        this.onlyDeviceName = list;
    }

    public void setOnlyLike(boolean z11) {
        this.onlyLike = z11;
    }

    public void setOnlyUnLick(boolean z11) {
        this.onlyUnLick = z11;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MemoriesFilterBean m89clone() {
        MemoriesFilterBean memoriesFilterBean = new MemoriesFilterBean();
        memoriesFilterBean.hasVideo = this.hasVideo;
        memoriesFilterBean.hasCloudVideo = this.hasCloudVideo;
        memoriesFilterBean.hasPicture = this.hasPicture;
        memoriesFilterBean.onlyDeviceName = this.onlyDeviceName;
        memoriesFilterBean.onlyLike = this.onlyLike;
        memoriesFilterBean.onlyUnLick = this.onlyUnLick;
        memoriesFilterBean.designatedDeviceidMD5 = this.designatedDeviceidMD5;
        memoriesFilterBean.hasSummaryVideo = this.hasSummaryVideo;
        return memoriesFilterBean;
    }
}
