package com.tplink.iot.cloud.bean.thing.common;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class FirmwareDownloadState {
    public static final int UPGRADE_STATE_CHECK_FAIL = -1002;
    public static final int UPGRADE_STATE_DOWNLOADED = 3;
    public static final int UPGRADE_STATE_DOWNLOADED_BUT_NOT_TRANSFERRED = 4;
    public static final int UPGRADE_STATE_DOWNLOADING = 2;
    public static final int UPGRADE_STATE_DOWNLOAD_FAIL = -1001;
    public static final int UPGRADE_STATE_IDLE = 0;
    public static final int UPGRADE_STATE_LOW_BATTERY = -1004;
    public static final int UPGRADE_STATE_PREPARING = 1;
    public static final int UPGRADE_STATE_TRANSFER_FAIL = -1003;

    @c("auto_upgrade")
    private boolean autoUpgrade;

    @c("download_progress")
    private int downloadProgress;

    @c("reboot_time")
    private int rebootTime;
    private int status;

    @c("upgrade_time")
    private int upgradeTime;

    public int getDownloadProgress() {
        return this.downloadProgress;
    }

    public int getRebootTime() {
        return this.rebootTime;
    }

    public int getStatus() {
        return this.status;
    }

    public int getUpgradeTime() {
        return this.upgradeTime;
    }

    public boolean isAutoUpgrade() {
        return this.autoUpgrade;
    }

    public void setAutoUpgrade(boolean z11) {
        this.autoUpgrade = z11;
    }

    public void setDownloadProgress(int i11) {
        this.downloadProgress = i11;
    }

    public void setRebootTime(int i11) {
        this.rebootTime = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public void setUpgradeTime(int i11) {
        this.upgradeTime = i11;
    }
}
