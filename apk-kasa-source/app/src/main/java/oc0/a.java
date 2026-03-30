package oc0;

import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;

/* JADX INFO: compiled from: StreamDisplayCommonCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    void changeVideoBitStreamType(String deviceIDMD5, BitStreamType bitStreamType, boolean success, int errorCode);

    void displayDestroy();

    void displayNetworkSpeed(float kBs);

    void framePerSecond(String deviceIDMD5, int fps);

    void hideLoadingView();

    void onSnapshotComplete(String uri);

    void onStreamFinish();

    void onVisionScaleChanged(float scaleRadio);

    void playFatalException(Exception e11);

    void recordFailed(int errorCode);

    void recordProgress(long recordTime);

    void recordStart();

    void recordStop();

    void recordSuccess(int recordDuration, String filePath);

    void relayPreviewTimeLimit(int timeoutSeconds);

    void retryResolutions(BitStreamType bitStreamType);

    void showLoadingView();

    void startHoldToTalk();

    void stopHoldToTalk();
}
