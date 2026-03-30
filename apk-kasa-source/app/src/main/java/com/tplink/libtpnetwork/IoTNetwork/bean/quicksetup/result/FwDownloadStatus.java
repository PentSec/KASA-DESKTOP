package com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class FwDownloadStatus implements Serializable {
    public static final int ERROR_CODE_FW_ALL_SUCCESS = 6;
    public static final int ERROR_CODE_FW_DOWNLOADED_BUT_NOT_TRANSFERRED = 7;
    public static final int ERROR_CODE_FW_DOWNLOAD_FAIL = 3;
    public static final int ERROR_CODE_FW_DOWNLOAD_PROGRESS = 4;
    public static final int ERROR_CODE_FW_SEND_DOWNLOAD_FAIL = 1;
    public static final int ERROR_CODE_FW_SEND_DOWNLOAD_SUCCESS = 2;
    public static final int ERROR_CODE_FW_START_INSTALL = 5;
    public static final int ERROR_CODE_FW_TRANSFER_FAIL = 8;
    private int downloadProgress;
    private int errorCode;
    private int installTime;

    public FwDownloadStatus(int i11) {
        this.errorCode = i11;
    }

    public int getDownloadProgress() {
        return this.downloadProgress;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getInstallTime() {
        return this.installTime;
    }

    public void setDownloadProgress(int i11) {
        this.downloadProgress = i11;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setInstallTime(int i11) {
        this.installTime = i11;
    }
}
