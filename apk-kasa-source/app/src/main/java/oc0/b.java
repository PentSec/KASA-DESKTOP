package oc0;

/* JADX INFO: compiled from: StreamDisplayPanoramaCallback.java */
/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void onPanoFailed(int errorCode, String msg);

    void onPanoProcess(int width, int height, int stride, float progress);

    void onPanoSuccess(String imagePath, int angle, int width, int height, boolean isCapture);
}
