package com.tplink.libmediaapi.common.apicallback;

/* JADX INFO: loaded from: classes6.dex */
public interface StreamDisplayPanoramaCallback {
    void onPanoFailed(int errorCode, String msg);

    void onPanoProcess(int width, int height, int stride, float progress);

    void onPanoSuccess(String imagePath, int angle, int width, int height, boolean isCapture);
}
