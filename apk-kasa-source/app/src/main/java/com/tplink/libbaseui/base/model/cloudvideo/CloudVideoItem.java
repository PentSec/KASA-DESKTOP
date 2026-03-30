package com.tplink.libbaseui.base.model.cloudvideo;

import androidx.annotation.Nullable;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CloudVideoItem {
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_VIDEO = 1;
    private CloudVideoV2 mCloudVideo;
    private String mDisplayTime;

    @Nullable
    private List<String> mEventTypes;
    private boolean mHasVideo;
    private int mType;

    public CloudVideoItem(CloudVideoV2 cloudVideoV2, int i11) {
        this.mCloudVideo = cloudVideoV2;
        this.mType = i11;
    }

    public CloudVideoV2 getCloudVideo() {
        return this.mCloudVideo;
    }

    public String getDisplayTime() {
        return this.mDisplayTime;
    }

    @Nullable
    public List<String> getEventTypes() {
        return this.mEventTypes;
    }

    @Nullable
    public List<String> getEventTypesByAppSupport() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.mEventTypes;
        if (list == null || list.isEmpty()) {
            return this.mEventTypes;
        }
        for (String str : this.mEventTypes) {
            if (EnumVideoEventType.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public int getType() {
        return this.mType;
    }

    public boolean isHasVideo() {
        return this.mHasVideo;
    }

    public void setCloudVideo(CloudVideoV2 cloudVideoV2) {
        this.mCloudVideo = cloudVideoV2;
    }

    public void setDisplayTime(String str) {
        this.mDisplayTime = str;
    }

    public void setEventTypes(@Nullable List<String> list) {
        this.mEventTypes = list;
    }

    public void setHasVideo() {
        CloudVideoV2 cloudVideoV2 = this.mCloudVideo;
        boolean z11 = false;
        if (cloudVideoV2 == null) {
            this.mHasVideo = false;
            return;
        }
        List<PartCloudVideoSecure> partCloudVideos = cloudVideoV2.getPartCloudVideos();
        if (partCloudVideos != null && !partCloudVideos.isEmpty()) {
            z11 = true;
        }
        this.mHasVideo = z11;
    }

    public void setType(int i11) {
        this.mType = i11;
    }
}
