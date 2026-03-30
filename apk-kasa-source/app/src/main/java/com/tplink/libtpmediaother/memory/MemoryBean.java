package com.tplink.libtpmediaother.memory;

import androidx.annotation.Nullable;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class MemoryBean implements Serializable {
    private String deviceAlias;
    private String deviceAvatarUrl;
    private FileMemoryInfo.FileCategory fileCategory;
    private long groupId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f70081id;
    private int imageAngle;
    private boolean isMark;
    private String locationName;
    private String thumbnailPath;
    private long timestamp;
    private int videoLength;
    private String videoPath;
    private String viewRatio;

    public String getDeviceAlias() {
        return this.deviceAlias;
    }

    public String getDeviceAvatarUrl() {
        return this.deviceAvatarUrl;
    }

    @Nullable
    public FileMemoryInfo.FileCategory getFileCategory() {
        return this.fileCategory;
    }

    public long getGroupId() {
        return this.groupId;
    }

    public long getId() {
        return this.f70081id;
    }

    public int getImageAngle() {
        return this.imageAngle;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVideoLength() {
        return this.videoLength;
    }

    public String getVideoPath() {
        return this.videoPath;
    }

    public String getViewRatio() {
        return this.viewRatio;
    }

    public boolean isMark() {
        return this.isMark;
    }

    public void setDeviceAlias(String str) {
        this.deviceAlias = str;
    }

    public void setDeviceAvatarUrl(String str) {
        this.deviceAvatarUrl = str;
    }

    public void setFileCategory(FileMemoryInfo.FileCategory fileCategory) {
        this.fileCategory = fileCategory;
    }

    public void setGroupId(long j11) {
        this.groupId = j11;
    }

    public void setId(long j11) {
        this.f70081id = j11;
    }

    public void setImageAngle(int i11) {
        this.imageAngle = i11;
    }

    public void setLocationName(String str) {
        this.locationName = str;
    }

    public void setMark(boolean z11) {
        this.isMark = z11;
    }

    public void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void setVideoLength(int i11) {
        this.videoLength = i11;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
    }

    public void setViewRatio(String str) {
        this.viewRatio = str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MemoryBean m106clone() {
        MemoryBean memoryBean = new MemoryBean();
        memoryBean.setId(this.f70081id);
        memoryBean.setViewRatio(this.viewRatio);
        memoryBean.setGroupId(this.groupId);
        memoryBean.setDeviceAvatarUrl(this.deviceAvatarUrl);
        memoryBean.setDeviceAlias(this.deviceAlias);
        memoryBean.setMark(this.isMark);
        memoryBean.setTimestamp(this.timestamp);
        memoryBean.setVideoPath(this.videoPath);
        memoryBean.setThumbnailPath(this.thumbnailPath);
        memoryBean.setVideoLength(this.videoLength);
        memoryBean.setLocationName(this.locationName);
        memoryBean.setImageAngle(this.imageAngle);
        return memoryBean;
    }

    public void setFileCategory(int i11) {
        this.fileCategory = FileMemoryInfo.FileCategory.fromValue(i11);
    }
}
